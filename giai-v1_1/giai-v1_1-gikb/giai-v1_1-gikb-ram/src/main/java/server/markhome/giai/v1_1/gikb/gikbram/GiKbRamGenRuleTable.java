
// Description: Java 25 in-memory RAM DbIO implementation for GenRule.

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.gikb - Guided Intelligence Architecture Implementation v1.1.42 GiKB - Guided Intelligence Knowledge Base
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Knowledge Base definition and implementation.
 *	
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate
 *	International or Canadian Legal Restrictions on Software Development and Deployment.
 *	
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *	
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian Application
 *	Source Code Development, Deployment, and Distribution.
 *	
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the
 *	License or Commercial License applicable to the source code files in question.
 *	
 *	Samples of the Commercial License permission grants are available at the following URL.  You should also have received samples of the commercial licenses with
 *	this module of application code or configuration and driver data.
 *	
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *		file:sample-giai-v1_1-ethical-development-license.txt
 *		file:sample-giai-v1_1-ethical-deployment-license.txt
 *		file:sample-giai-v1_1-ethical-distribution-license.txt
 *		file:sample-giai-v1_1-transferrable-ethical-license.txt
 *	
 *	but do not actually grant any permissions to your organization as they have not yet been negotiated for, paid for, or delivered to your organization; they are
 *	only examples of what permissions the Commercial Licenses grant.
 *	
 *	You may obtain a copy of the General Public License at:
 *	
 *		http://gnu.org/
 *	
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com.
 *	
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
 */

package server.markhome.giai.v1_1.gikb.gikbram;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikb.buff.*;
import server.markhome.giai.v1_1.gikb.gikbobj.*;

/*
 *	GiKbRamGenRuleTable in-memory RAM DbIO implementation
 *	for GenRule.
 */
public class GiKbRamGenRuleTable
	implements IGiKbGenRuleTable
{
	private IGiKbSchema schema;
	private Map< IGiKbGenItemPKey,
				GiKbBuffGenRule > dictByPKey
		= new HashMap< IGiKbGenItemPKey,
				GiKbBuffGenRule >();
	private Map< GiKbBuffGenRuleByBodyIdxKey,
				Map< GiKbBuffGenItemPKey,
					GiKbBuffGenRule >> dictByBodyIdx
		= new HashMap< GiKbBuffGenRuleByBodyIdxKey,
				Map< GiKbBuffGenItemPKey,
					GiKbBuffGenRule >>();

	public GiKbRamGenRuleTable( IGiKbSchema argSchema ) {
		schema = argSchema;
	}

	public GiKbBuffGenItem ensureRec(IGiKbGenItem rec) {
		if (rec == null) {
			return( null );
		}
		else {
			return (((GiKbBuffGenItemFactoryService)(schema.getGiKbBuffFactory().getFactoryGenItem())).ensureRec(rec));
		}
	}

	@Override
	public IGiKbGenRule createGenRule( IGiKbAuthorization Authorization,
		IGiKbGenRule iBuff )
	{
		final String S_ProcName = "createGenRule";
		
		GiKbBuffGenRule Buff = (GiKbBuffGenRule)(schema.getTableGenItem().createGenItem( Authorization,
			iBuff ));
		GiKbBuffGenItemPKey pkey = (GiKbBuffGenItemPKey)(schema.getGiKbBuffFactory().getFactoryGenItem().newPKey());
		pkey = (GiKbBuffGenItemPKey)Buff.getPKey();
		GiKbBuffGenRuleByBodyIdxKey keyBodyIdx = (GiKbBuffGenRuleByBodyIdxKey)schema.getGiKbBuffFactory().getFactoryGenRule().newByBodyIdxKey();
		keyBodyIdx.setOptionalBodyTenantId( Buff.getOptionalBodyTenantId() );
		keyBodyIdx.setOptionalBodyGelCacheId( Buff.getOptionalBodyGelCacheId() );
		keyBodyIdx.setOptionalBodyGelId( Buff.getOptionalBodyGelId() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		// Validate foreign keys

		{
			boolean allNull = true;
			allNull = false;
			allNull = false;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableGenItem().readDerivedByItemIdIdx( Authorization,
						Buff.getRequiredTenantId(),
						Buff.getRequiredCartridgeId(),
						Buff.getRequiredItemId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Superclass",
						"Superclass",
						"SuperClass",
						"SuperClass",
						"GenItem",
						"GenItem",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< GiKbBuffGenItemPKey, GiKbBuffGenRule > subdictBodyIdx;
		if( dictByBodyIdx.containsKey( keyBodyIdx ) ) {
			subdictBodyIdx = dictByBodyIdx.get( keyBodyIdx );
		}
		else {
			subdictBodyIdx = new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenRule >();
			dictByBodyIdx.put( keyBodyIdx, subdictBodyIdx );
		}
		subdictBodyIdx.put( pkey, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IGiKbGenRule.CLASS_CODE) {
				GiKbBuffGenRule retbuff = ((GiKbBuffGenRule)(schema.getGiKbBuffFactory().getFactoryGenRule().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else if (classCode == IGiKbGenTrunc.CLASS_CODE) {
				GiKbBuffGenTrunc retbuff = ((GiKbBuffGenTrunc)(schema.getGiKbBuffFactory().getFactoryGenTrunc().newRec()));
				retbuff.set((IGiKbGenTrunc)Buff);
				return( retbuff );
			}
			else if (classCode == IGiKbGenFile.CLASS_CODE) {
				GiKbBuffGenFile retbuff = ((GiKbBuffGenFile)(schema.getGiKbBuffFactory().getFactoryGenFile().newRec()));
				retbuff.set((IGiKbGenFile)Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IGiKbGenRule readDerived( IGiKbAuthorization Authorization,
		long TenantId,
		long CartridgeId,
		long ItemId )
	{
		{	$implCommaIJavaOptAtomType$ testTenantId = TenantId;
			if (testTenantId == null) {
				return( null );
			}
		}
		{	$implCommaIJavaOptAtomType$ testCartridgeId = CartridgeId;
			if (testCartridgeId == null) {
				return( null );
			}
		}
		{	$implCommaIJavaOptAtomType$ testItemId = ItemId;
			if (testItemId == null) {
				return( null );
			}
		}
		GiKbBuffGenItemPKey key = (GiKbBuffGenItemPKey)(schema.getGiKbBuffFactory().getFactoryGenItem().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredCartridgeId( CartridgeId );
		key.setRequiredItemId( ItemId );
		return( readDerived( Authorization, key ) );
	}

	public IGiKbGenRule readDerived( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey PKey )
	{
		final String S_ProcName = "GiKbRamGenRule.readDerived";
		GiKbBuffGenItemPKey key = (GiKbBuffGenItemPKey)(schema.getGiKbBuffFactory().getFactoryGenItem().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredCartridgeId( PKey.getRequiredCartridgeId() );
		key.setRequiredItemId( PKey.getRequiredItemId() );
		IGiKbGenRule buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGenRule lockDerived( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey PKey )
	{
		final String S_ProcName = "GiKbRamGenRule.lockDerived";
		GiKbBuffGenItemPKey key = (GiKbBuffGenItemPKey)(schema.getGiKbBuffFactory().getFactoryGenItem().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredCartridgeId( PKey.getRequiredCartridgeId() );
		key.setRequiredItemId( PKey.getRequiredItemId() );
		IGiKbGenRule buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGenRule[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "GiKbRamGenRule.readAllDerived";
		IGiKbGenRule[] retList = new IGiKbGenRule[ dictByPKey.values().size() ];
		Iterator< GiKbBuffGenRule > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IGiKbGenRule[] readDerivedByTenantIdx( IGiKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "GiKbRamGenItem.readDerivedByTenantIdx";
		IGiKbGenItem buffList[] = schema.getTableGenItem().readDerivedByTenantIdx( Authorization,
			TenantId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IGiKbGenItem buff;
			ArrayList<IGiKbGenRule> filteredList = new ArrayList<IGiKbGenRule>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGenRule ) ) {
					filteredList.add( (IGiKbGenRule)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGenRule[0] ) );
		}
	}

	@Override
	public IGiKbGenRule[] readDerivedByCartIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long CartridgeId )
	{
		final String S_ProcName = "GiKbRamGenItem.readDerivedByCartIdx";
		IGiKbGenItem buffList[] = schema.getTableGenItem().readDerivedByCartIdx( Authorization,
			TenantId,
			CartridgeId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IGiKbGenItem buff;
			ArrayList<IGiKbGenRule> filteredList = new ArrayList<IGiKbGenRule>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGenRule ) ) {
					filteredList.add( (IGiKbGenRule)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGenRule[0] ) );
		}
	}

	@Override
	public IGiKbGenRule[] readDerivedByRuleTypeIdx( IGiKbAuthorization Authorization,
		short RuleTypeId )
	{
		final String S_ProcName = "GiKbRamGenItem.readDerivedByRuleTypeIdx";
		IGiKbGenItem buffList[] = schema.getTableGenItem().readDerivedByRuleTypeIdx( Authorization,
			RuleTypeId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IGiKbGenItem buff;
			ArrayList<IGiKbGenRule> filteredList = new ArrayList<IGiKbGenRule>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGenRule ) ) {
					filteredList.add( (IGiKbGenRule)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGenRule[0] ) );
		}
	}

	@Override
	public IGiKbGenRule[] readDerivedByToolSetIdx( IGiKbAuthorization Authorization,
		short ToolSetId )
	{
		final String S_ProcName = "GiKbRamGenItem.readDerivedByToolSetIdx";
		IGiKbGenItem buffList[] = schema.getTableGenItem().readDerivedByToolSetIdx( Authorization,
			ToolSetId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IGiKbGenItem buff;
			ArrayList<IGiKbGenRule> filteredList = new ArrayList<IGiKbGenRule>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGenRule ) ) {
					filteredList.add( (IGiKbGenRule)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGenRule[0] ) );
		}
	}

	@Override
	public IGiKbGenRule[] readDerivedByScopeIdx( IGiKbAuthorization Authorization,
		Short ScopeDefId )
	{
		final String S_ProcName = "GiKbRamGenItem.readDerivedByScopeIdx";
		IGiKbGenItem buffList[] = schema.getTableGenItem().readDerivedByScopeIdx( Authorization,
			ScopeDefId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IGiKbGenItem buff;
			ArrayList<IGiKbGenRule> filteredList = new ArrayList<IGiKbGenRule>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGenRule ) ) {
					filteredList.add( (IGiKbGenRule)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGenRule[0] ) );
		}
	}

	@Override
	public IGiKbGenRule[] readDerivedByGenDefIdx( IGiKbAuthorization Authorization,
		short GenDefId )
	{
		final String S_ProcName = "GiKbRamGenItem.readDerivedByGenDefIdx";
		IGiKbGenItem buffList[] = schema.getTableGenItem().readDerivedByGenDefIdx( Authorization,
			GenDefId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IGiKbGenItem buff;
			ArrayList<IGiKbGenRule> filteredList = new ArrayList<IGiKbGenRule>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGenRule ) ) {
					filteredList.add( (IGiKbGenRule)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGenRule[0] ) );
		}
	}

	@Override
	public IGiKbGenRule readDerivedByAltIdx( IGiKbAuthorization Authorization,
		String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId )
	{
		final String S_ProcName = "GiKbRamGenItem.readDerivedByAltIdx";
		IGiKbGenItem buff = schema.getTableGenItem().readDerivedByAltIdx( Authorization,
			Name,
			ToolSetId,
			ScopeDefId,
			GenDefId );
		if( buff == null ) {
			return( null );
		}
		else if( buff instanceof IGiKbGenRule ) {
			return( (IGiKbGenRule)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbGenRule[] readDerivedByGelExecIdx( IGiKbAuthorization Authorization,
		Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId )
	{
		final String S_ProcName = "GiKbRamGenItem.readDerivedByGelExecIdx";
		IGiKbGenItem buffList[] = schema.getTableGenItem().readDerivedByGelExecIdx( Authorization,
			GelExecutableTenantId,
			GelExecutableGelCacheId,
			GelExecutableId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IGiKbGenItem buff;
			ArrayList<IGiKbGenRule> filteredList = new ArrayList<IGiKbGenRule>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGenRule ) ) {
					filteredList.add( (IGiKbGenRule)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGenRule[0] ) );
		}
	}

	@Override
	public IGiKbGenRule[] readDerivedByProbeIdx( IGiKbAuthorization Authorization,
		Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId )
	{
		final String S_ProcName = "GiKbRamGenItem.readDerivedByProbeIdx";
		IGiKbGenItem buffList[] = schema.getTableGenItem().readDerivedByProbeIdx( Authorization,
			ProbeTenantId,
			ProbeCartridgeId,
			ProbeGenItemId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IGiKbGenItem buff;
			ArrayList<IGiKbGenRule> filteredList = new ArrayList<IGiKbGenRule>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGenRule ) ) {
					filteredList.add( (IGiKbGenRule)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGenRule[0] ) );
		}
	}

	@Override
	public IGiKbGenRule[] readDerivedByBodyIdx( IGiKbAuthorization Authorization,
		Long BodyTenantId,
		Long BodyGelCacheId,
		Long BodyGelId )
	{
		final String S_ProcName = "GiKbRamGenRule.readDerivedByBodyIdx";
		GiKbBuffGenRuleByBodyIdxKey key = (GiKbBuffGenRuleByBodyIdxKey)schema.getGiKbBuffFactory().getFactoryGenRule().newByBodyIdxKey();

		key.setOptionalBodyTenantId( BodyTenantId );
		key.setOptionalBodyGelCacheId( BodyGelCacheId );
		key.setOptionalBodyGelId( BodyGelId );
		IGiKbGenRule[] recArray;
		if( dictByBodyIdx.containsKey( key ) ) {
			Map< GiKbBuffGenItemPKey, GiKbBuffGenRule > subdictBodyIdx
				= dictByBodyIdx.get( key );
			recArray = new IGiKbGenRule[ subdictBodyIdx.size() ];
			Iterator< GiKbBuffGenRule > iter = subdictBodyIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGenItemPKey, GiKbBuffGenRule > subdictBodyIdx
				= new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenRule >();
			dictByBodyIdx.put( key, subdictBodyIdx );
			recArray = new IGiKbGenRule[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGenRule readDerivedByItemIdIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long CartridgeId,
		long ItemId )
	{
		final String S_ProcName = "GiKbRamGenItem.readDerivedByItemIdIdx() ";
		GiKbBuffGenItemPKey key = (GiKbBuffGenItemPKey)(schema.getGiKbBuffFactory().getFactoryGenItem().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredCartridgeId( CartridgeId );
		key.setRequiredItemId( ItemId );
		IGiKbGenRule buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGenRule readRec( IGiKbAuthorization Authorization,
		long TenantId,
		long CartridgeId,
		long ItemId )
	{
		GiKbBuffGenItemPKey key = (GiKbBuffGenItemPKey)(schema.getGiKbBuffFactory().getFactoryGenItem().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredCartridgeId( CartridgeId );
		key.setRequiredItemId( ItemId );
		return( readRec( Authorization, key ) );
	}

	@Override
	public IGiKbGenRule readRec( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey PKey )
	{
		final String S_ProcName = "GiKbRamGenRule.readRec";
		IGiKbGenRule buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbGenRule.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGenRule lockRec( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey PKey )
	{
		final String S_ProcName = "lockRec";
		IGiKbGenRule buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbGenRule.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGenRule[] readAllRec( IGiKbAuthorization Authorization )
	{
		final String S_ProcName = "GiKbRamGenRule.readAllRec";
		IGiKbGenRule buff;
		ArrayList<IGiKbGenRule> filteredList = new ArrayList<IGiKbGenRule>();
		IGiKbGenRule[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenRule.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenRule[0] ) );
	}

	@Override
	public IGiKbGenRule readRecByItemIdIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long CartridgeId,
		long ItemId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByItemIdIdx() ";
		IGiKbGenRule buff = readDerivedByItemIdIdx( Authorization,
			TenantId,
			CartridgeId,
			ItemId );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
			return( (IGiKbGenRule)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbGenRule[] readRecByTenantIdx( IGiKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByTenantIdx() ";
		IGiKbGenRule buff;
		ArrayList<IGiKbGenRule> filteredList = new ArrayList<IGiKbGenRule>();
		IGiKbGenRule[] buffList = readDerivedByTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenRule)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenRule[0] ) );
	}

	@Override
	public IGiKbGenRule[] readRecByCartIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long CartridgeId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByCartIdx() ";
		IGiKbGenRule buff;
		ArrayList<IGiKbGenRule> filteredList = new ArrayList<IGiKbGenRule>();
		IGiKbGenRule[] buffList = readDerivedByCartIdx( Authorization,
			TenantId,
			CartridgeId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenRule)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenRule[0] ) );
	}

	@Override
	public IGiKbGenRule[] readRecByRuleTypeIdx( IGiKbAuthorization Authorization,
		short RuleTypeId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByRuleTypeIdx() ";
		IGiKbGenRule buff;
		ArrayList<IGiKbGenRule> filteredList = new ArrayList<IGiKbGenRule>();
		IGiKbGenRule[] buffList = readDerivedByRuleTypeIdx( Authorization,
			RuleTypeId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenRule)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenRule[0] ) );
	}

	@Override
	public IGiKbGenRule[] readRecByToolSetIdx( IGiKbAuthorization Authorization,
		short ToolSetId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByToolSetIdx() ";
		IGiKbGenRule buff;
		ArrayList<IGiKbGenRule> filteredList = new ArrayList<IGiKbGenRule>();
		IGiKbGenRule[] buffList = readDerivedByToolSetIdx( Authorization,
			ToolSetId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenRule)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenRule[0] ) );
	}

	@Override
	public IGiKbGenRule[] readRecByScopeIdx( IGiKbAuthorization Authorization,
		Short ScopeDefId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByScopeIdx() ";
		IGiKbGenRule buff;
		ArrayList<IGiKbGenRule> filteredList = new ArrayList<IGiKbGenRule>();
		IGiKbGenRule[] buffList = readDerivedByScopeIdx( Authorization,
			ScopeDefId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenRule)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenRule[0] ) );
	}

	@Override
	public IGiKbGenRule[] readRecByGenDefIdx( IGiKbAuthorization Authorization,
		short GenDefId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByGenDefIdx() ";
		IGiKbGenRule buff;
		ArrayList<IGiKbGenRule> filteredList = new ArrayList<IGiKbGenRule>();
		IGiKbGenRule[] buffList = readDerivedByGenDefIdx( Authorization,
			GenDefId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenRule)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenRule[0] ) );
	}

	@Override
	public IGiKbGenRule readRecByAltIdx( IGiKbAuthorization Authorization,
		String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByAltIdx() ";
		IGiKbGenRule buff = readDerivedByAltIdx( Authorization,
			Name,
			ToolSetId,
			ScopeDefId,
			GenDefId );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
			return( (IGiKbGenRule)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbGenRule[] readRecByGelExecIdx( IGiKbAuthorization Authorization,
		Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByGelExecIdx() ";
		IGiKbGenRule buff;
		ArrayList<IGiKbGenRule> filteredList = new ArrayList<IGiKbGenRule>();
		IGiKbGenRule[] buffList = readDerivedByGelExecIdx( Authorization,
			GelExecutableTenantId,
			GelExecutableGelCacheId,
			GelExecutableId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenRule)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenRule[0] ) );
	}

	@Override
	public IGiKbGenRule[] readRecByProbeIdx( IGiKbAuthorization Authorization,
		Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByProbeIdx() ";
		IGiKbGenRule buff;
		ArrayList<IGiKbGenRule> filteredList = new ArrayList<IGiKbGenRule>();
		IGiKbGenRule[] buffList = readDerivedByProbeIdx( Authorization,
			ProbeTenantId,
			ProbeCartridgeId,
			ProbeGenItemId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenRule)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenRule[0] ) );
	}

	@Override
	public IGiKbGenRule[] readRecByBodyIdx( IGiKbAuthorization Authorization,
		Long BodyTenantId,
		Long BodyGelCacheId,
		Long BodyGelId )
	{
		final String S_ProcName = "GiKbRamGenRule.readRecByBodyIdx() ";
		IGiKbGenRule buff;
		ArrayList<IGiKbGenRule> filteredList = new ArrayList<IGiKbGenRule>();
		IGiKbGenRule[] buffList = readDerivedByBodyIdx( Authorization,
			BodyTenantId,
			BodyGelCacheId,
			BodyGelId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenRule.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenRule)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenRule[0] ) );
	}

	@Override
	public IGiKbGenRule updateGenRule( IGiKbAuthorization Authorization,
		IGiKbGenRule iBuff )
	{
		GiKbBuffGenRule Buff = (GiKbBuffGenRule)(schema.getTableGenItem().updateGenItem( Authorization,	iBuff ));
		GiKbBuffGenItemPKey pkey = (GiKbBuffGenItemPKey)(schema.getGiKbBuffFactory().getFactoryGenItem().newPKey());
		pkey = (GiKbBuffGenItemPKey)Buff.getPKey();
		GiKbBuffGenRule existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateGenRule",
				"Existing record not found",
				"Existing record not found",
				"GenRule",
				"GenRule",
				pkey );
		}
		GiKbBuffGenRuleByBodyIdxKey existingKeyBodyIdx = (GiKbBuffGenRuleByBodyIdxKey)schema.getGiKbBuffFactory().getFactoryGenRule().newByBodyIdxKey();
		existingKeyBodyIdx.setOptionalBodyTenantId( existing.getOptionalBodyTenantId() );
		existingKeyBodyIdx.setOptionalBodyGelCacheId( existing.getOptionalBodyGelCacheId() );
		existingKeyBodyIdx.setOptionalBodyGelId( existing.getOptionalBodyGelId() );

		GiKbBuffGenRuleByBodyIdxKey newKeyBodyIdx = (GiKbBuffGenRuleByBodyIdxKey)schema.getGiKbBuffFactory().getFactoryGenRule().newByBodyIdxKey();
		newKeyBodyIdx.setOptionalBodyTenantId( Buff.getOptionalBodyTenantId() );
		newKeyBodyIdx.setOptionalBodyGelCacheId( Buff.getOptionalBodyGelCacheId() );
		newKeyBodyIdx.setOptionalBodyGelId( Buff.getOptionalBodyGelId() );

		// Check unique indexes

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableGenItem().readDerivedByItemIdIdx( Authorization,
						Buff.getRequiredTenantId(),
						Buff.getRequiredCartridgeId(),
						Buff.getRequiredItemId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateGenRule",
						"Superclass",
						"Superclass",
						"SuperClass",
						"SuperClass",
						"GenItem",
						"GenItem",
						null );
				}
			}
		}

		// Update is valid

		Map< GiKbBuffGenItemPKey, GiKbBuffGenRule > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		subdict = dictByBodyIdx.get( existingKeyBodyIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByBodyIdx.containsKey( newKeyBodyIdx ) ) {
			subdict = dictByBodyIdx.get( newKeyBodyIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenRule >();
			dictByBodyIdx.put( newKeyBodyIdx, subdict );
		}
		subdict.put( pkey, Buff );

		return(Buff);
	}

	@Override
	public void deleteGenRule( IGiKbAuthorization Authorization,
		IGiKbGenRule iBuff )
	{
		final String S_ProcName = "GiKbRamGenRuleTable.deleteGenRule() ";
		GiKbBuffGenRule Buff = (GiKbBuffGenRule)ensureRec(iBuff);
		int classCode;
		GiKbBuffGenItemPKey pkey = (GiKbBuffGenItemPKey)(Buff.getPKey());
		GiKbBuffGenRule existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteGenRule",
				pkey );
		}
		// Short circuit self-referential code to prevent stack overflows
		if( null != schema.getTableGelExecutable().readDerivedByPIdx( Authorization,
						existing.getOptionalBodyTenantId(),
						existing.getOptionalBodyGelCacheId(),
						existing.getOptionalBodyGelId() ) ) {
			schema.getTableGelExecutable().deleteGelExecutableByPIdx( Authorization,
						existing.getOptionalBodyTenantId(),
						existing.getOptionalBodyGelCacheId(),
						existing.getOptionalBodyGelId() );
		}
		// Short circuit self-referential code to prevent stack overflows
		if( null != schema.getTableGelExecutable().readDerivedByPIdx( Authorization,
						existing.getOptionalGelExecutableTenantId(),
						existing.getOptionalGelExecutableGelCacheId(),
						existing.getOptionalGelExecutableId() ) ) {
			schema.getTableGelExecutable().deleteGelExecutableByPIdx( Authorization,
						existing.getOptionalGelExecutableTenantId(),
						existing.getOptionalGelExecutableGelCacheId(),
						existing.getOptionalGelExecutableId() );
		}
		GiKbBuffGenRuleByBodyIdxKey keyBodyIdx = (GiKbBuffGenRuleByBodyIdxKey)schema.getGiKbBuffFactory().getFactoryGenRule().newByBodyIdxKey();
		keyBodyIdx.setOptionalBodyTenantId( existing.getOptionalBodyTenantId() );
		keyBodyIdx.setOptionalBodyGelCacheId( existing.getOptionalBodyGelCacheId() );
		keyBodyIdx.setOptionalBodyGelId( existing.getOptionalBodyGelId() );

		// Validate reverse foreign keys

		if( schema.getTableGenTrunc().readDerivedByItemIdIdx( Authorization,
					existing.getRequiredTenantId(),
					existing.getRequiredCartridgeId(),
					existing.getRequiredItemId() ) != null )
		{
			throw new CFDependentsDetectedException( getClass(),
				"deleteGenRule",
				"Superclass",
				"Superclass",
				"SuperClass",
				"SuperClass",
				"GenTrunc",
				"GenTrunc",
				pkey );
		}

		if( schema.getTableGenFile().readDerivedByItemIdIdx( Authorization,
					existing.getRequiredTenantId(),
					existing.getRequiredCartridgeId(),
					existing.getRequiredItemId() ) != null )
		{
			throw new CFDependentsDetectedException( getClass(),
				"deleteGenRule",
				"Superclass",
				"Superclass",
				"SuperClass",
				"SuperClass",
				"GenFile",
				"GenFile",
				pkey );
		}

		// Delete is valid
		Map< GiKbBuffGenItemPKey, GiKbBuffGenRule > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByBodyIdx.get( keyBodyIdx );
		subdict.remove( pkey );

		schema.getTableGenItem().deleteGenItem( Authorization,
			Buff );
	}
	@Override
	public void deleteGenRuleByBodyIdx( IGiKbAuthorization Authorization,
		Long argBodyTenantId,
		Long argBodyGelCacheId,
		Long argBodyGelId )
	{
		GiKbBuffGenRuleByBodyIdxKey key = (GiKbBuffGenRuleByBodyIdxKey)schema.getGiKbBuffFactory().getFactoryGenRule().newByBodyIdxKey();
		key.setOptionalBodyTenantId( argBodyTenantId );
		key.setOptionalBodyGelCacheId( argBodyGelCacheId );
		key.setOptionalBodyGelId( argBodyGelId );
		deleteGenRuleByBodyIdx( Authorization, key );
	}

	@Override
	public void deleteGenRuleByBodyIdx( IGiKbAuthorization Authorization,
		IGiKbGenRuleByBodyIdxKey argKey )
	{
		final String S_ProcName = "deleteGenRuleByBodyIdx";
		GiKbBuffGenRule cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalBodyTenantId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalBodyGelCacheId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalBodyGelId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenRule> matchSet = new LinkedList<GiKbBuffGenRule>();
		Iterator<GiKbBuffGenRule> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenRule> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenRule)(schema.getTableGenRule().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			int subClassCode = cur.getClassCode();
			if( IGiKbGenRule.CLASS_CODE == subClassCode ) {
				schema.getTableGenRule().deleteGenRule( Authorization, cur );
			}
			else if( IGiKbGenTrunc.CLASS_CODE == subClassCode ) {
				schema.getTableGenTrunc().deleteGenTrunc( Authorization, (IGiKbGenTrunc)cur );
			}
			else if( IGiKbGenFile.CLASS_CODE == subClassCode ) {
				schema.getTableGenFile().deleteGenFile( Authorization, (IGiKbGenFile)cur );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-delete-by-suffix-class-walker-", (Integer)subClassCode, "Classcode not recognized: " + Integer.toString(subClassCode));
			}
		}
	}

	@Override
	public void deleteGenRuleByItemIdIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long CartridgeId,
		long ItemId )
	{
		GiKbBuffGenItemPKey key = (GiKbBuffGenItemPKey)(schema.getGiKbBuffFactory().getFactoryGenItem().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredCartridgeId( CartridgeId );
		key.setRequiredItemId( ItemId );
		deleteGenRuleByItemIdIdx( Authorization, key );
	}

	@Override
	public void deleteGenRuleByItemIdIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey PKey )
	{
		final String S_ProcName = "deleteGenRuleByItemIdIdx";
		GiKbBuffGenItemPKey key = (GiKbBuffGenItemPKey)(schema.getGiKbBuffFactory().getFactoryGenItem().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredCartridgeId( PKey.getRequiredCartridgeId() );
		key.setRequiredItemId( PKey.getRequiredItemId() );
		GiKbBuffGenItemPKey argKey = key;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		GiKbBuffGenRule cur;
		LinkedList<GiKbBuffGenRule> matchSet = new LinkedList<GiKbBuffGenRule>();
		Iterator<GiKbBuffGenRule> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenRule> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenRule)(schema.getTableGenRule().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			int subClassCode = cur.getClassCode();
			if( IGiKbGenRule.CLASS_CODE == subClassCode ) {
				schema.getTableGenRule().deleteGenRule( Authorization, cur );
			}
			else if( IGiKbGenTrunc.CLASS_CODE == subClassCode ) {
				schema.getTableGenTrunc().deleteGenTrunc( Authorization, (IGiKbGenTrunc)cur );
			}
			else if( IGiKbGenFile.CLASS_CODE == subClassCode ) {
				schema.getTableGenFile().deleteGenFile( Authorization, (IGiKbGenFile)cur );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-delete-by-suffix-class-walker-", (Integer)subClassCode, "Classcode not recognized: " + Integer.toString(subClassCode));
			}
		}
	}

	@Override
	public void deleteGenRuleByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		GiKbBuffGenItemByTenantIdxKey key = (GiKbBuffGenItemByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteGenRuleByTenantIdx( Authorization, key );
	}

	@Override
	public void deleteGenRuleByTenantIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByTenantIdxKey argKey )
	{
		final String S_ProcName = "deleteGenRuleByTenantIdx";
		GiKbBuffGenRule cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenRule> matchSet = new LinkedList<GiKbBuffGenRule>();
		Iterator<GiKbBuffGenRule> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenRule> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenRule)(schema.getTableGenRule().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			int subClassCode = cur.getClassCode();
			if( IGiKbGenRule.CLASS_CODE == subClassCode ) {
				schema.getTableGenRule().deleteGenRule( Authorization, cur );
			}
			else if( IGiKbGenTrunc.CLASS_CODE == subClassCode ) {
				schema.getTableGenTrunc().deleteGenTrunc( Authorization, (IGiKbGenTrunc)cur );
			}
			else if( IGiKbGenFile.CLASS_CODE == subClassCode ) {
				schema.getTableGenFile().deleteGenFile( Authorization, (IGiKbGenFile)cur );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-delete-by-suffix-class-walker-", (Integer)subClassCode, "Classcode not recognized: " + Integer.toString(subClassCode));
			}
		}
	}

	@Override
	public void deleteGenRuleByCartIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argCartridgeId )
	{
		GiKbBuffGenItemByCartIdxKey key = (GiKbBuffGenItemByCartIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByCartIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredCartridgeId( argCartridgeId );
		deleteGenRuleByCartIdx( Authorization, key );
	}

	@Override
	public void deleteGenRuleByCartIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByCartIdxKey argKey )
	{
		final String S_ProcName = "deleteGenRuleByCartIdx";
		GiKbBuffGenRule cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenRule> matchSet = new LinkedList<GiKbBuffGenRule>();
		Iterator<GiKbBuffGenRule> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenRule> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenRule)(schema.getTableGenRule().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			int subClassCode = cur.getClassCode();
			if( IGiKbGenRule.CLASS_CODE == subClassCode ) {
				schema.getTableGenRule().deleteGenRule( Authorization, cur );
			}
			else if( IGiKbGenTrunc.CLASS_CODE == subClassCode ) {
				schema.getTableGenTrunc().deleteGenTrunc( Authorization, (IGiKbGenTrunc)cur );
			}
			else if( IGiKbGenFile.CLASS_CODE == subClassCode ) {
				schema.getTableGenFile().deleteGenFile( Authorization, (IGiKbGenFile)cur );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-delete-by-suffix-class-walker-", (Integer)subClassCode, "Classcode not recognized: " + Integer.toString(subClassCode));
			}
		}
	}

	@Override
	public void deleteGenRuleByRuleTypeIdx( IGiKbAuthorization Authorization,
		short argRuleTypeId )
	{
		GiKbBuffGenItemByRuleTypeIdxKey key = (GiKbBuffGenItemByRuleTypeIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByRuleTypeIdxKey();
		key.setRequiredRuleTypeId( argRuleTypeId );
		deleteGenRuleByRuleTypeIdx( Authorization, key );
	}

	@Override
	public void deleteGenRuleByRuleTypeIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByRuleTypeIdxKey argKey )
	{
		final String S_ProcName = "deleteGenRuleByRuleTypeIdx";
		GiKbBuffGenRule cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenRule> matchSet = new LinkedList<GiKbBuffGenRule>();
		Iterator<GiKbBuffGenRule> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenRule> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenRule)(schema.getTableGenRule().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			int subClassCode = cur.getClassCode();
			if( IGiKbGenRule.CLASS_CODE == subClassCode ) {
				schema.getTableGenRule().deleteGenRule( Authorization, cur );
			}
			else if( IGiKbGenTrunc.CLASS_CODE == subClassCode ) {
				schema.getTableGenTrunc().deleteGenTrunc( Authorization, (IGiKbGenTrunc)cur );
			}
			else if( IGiKbGenFile.CLASS_CODE == subClassCode ) {
				schema.getTableGenFile().deleteGenFile( Authorization, (IGiKbGenFile)cur );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-delete-by-suffix-class-walker-", (Integer)subClassCode, "Classcode not recognized: " + Integer.toString(subClassCode));
			}
		}
	}

	@Override
	public void deleteGenRuleByToolSetIdx( IGiKbAuthorization Authorization,
		short argToolSetId )
	{
		GiKbBuffGenItemByToolSetIdxKey key = (GiKbBuffGenItemByToolSetIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByToolSetIdxKey();
		key.setRequiredToolSetId( argToolSetId );
		deleteGenRuleByToolSetIdx( Authorization, key );
	}

	@Override
	public void deleteGenRuleByToolSetIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByToolSetIdxKey argKey )
	{
		final String S_ProcName = "deleteGenRuleByToolSetIdx";
		GiKbBuffGenRule cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenRule> matchSet = new LinkedList<GiKbBuffGenRule>();
		Iterator<GiKbBuffGenRule> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenRule> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenRule)(schema.getTableGenRule().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			int subClassCode = cur.getClassCode();
			if( IGiKbGenRule.CLASS_CODE == subClassCode ) {
				schema.getTableGenRule().deleteGenRule( Authorization, cur );
			}
			else if( IGiKbGenTrunc.CLASS_CODE == subClassCode ) {
				schema.getTableGenTrunc().deleteGenTrunc( Authorization, (IGiKbGenTrunc)cur );
			}
			else if( IGiKbGenFile.CLASS_CODE == subClassCode ) {
				schema.getTableGenFile().deleteGenFile( Authorization, (IGiKbGenFile)cur );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-delete-by-suffix-class-walker-", (Integer)subClassCode, "Classcode not recognized: " + Integer.toString(subClassCode));
			}
		}
	}

	@Override
	public void deleteGenRuleByScopeIdx( IGiKbAuthorization Authorization,
		Short argScopeDefId )
	{
		GiKbBuffGenItemByScopeIdxKey key = (GiKbBuffGenItemByScopeIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByScopeIdxKey();
		key.setOptionalScopeDefId( argScopeDefId );
		deleteGenRuleByScopeIdx( Authorization, key );
	}

	@Override
	public void deleteGenRuleByScopeIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByScopeIdxKey argKey )
	{
		final String S_ProcName = "deleteGenRuleByScopeIdx";
		GiKbBuffGenRule cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalScopeDefId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenRule> matchSet = new LinkedList<GiKbBuffGenRule>();
		Iterator<GiKbBuffGenRule> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenRule> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenRule)(schema.getTableGenRule().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			int subClassCode = cur.getClassCode();
			if( IGiKbGenRule.CLASS_CODE == subClassCode ) {
				schema.getTableGenRule().deleteGenRule( Authorization, cur );
			}
			else if( IGiKbGenTrunc.CLASS_CODE == subClassCode ) {
				schema.getTableGenTrunc().deleteGenTrunc( Authorization, (IGiKbGenTrunc)cur );
			}
			else if( IGiKbGenFile.CLASS_CODE == subClassCode ) {
				schema.getTableGenFile().deleteGenFile( Authorization, (IGiKbGenFile)cur );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-delete-by-suffix-class-walker-", (Integer)subClassCode, "Classcode not recognized: " + Integer.toString(subClassCode));
			}
		}
	}

	@Override
	public void deleteGenRuleByGenDefIdx( IGiKbAuthorization Authorization,
		short argGenDefId )
	{
		GiKbBuffGenItemByGenDefIdxKey key = (GiKbBuffGenItemByGenDefIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByGenDefIdxKey();
		key.setRequiredGenDefId( argGenDefId );
		deleteGenRuleByGenDefIdx( Authorization, key );
	}

	@Override
	public void deleteGenRuleByGenDefIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByGenDefIdxKey argKey )
	{
		final String S_ProcName = "deleteGenRuleByGenDefIdx";
		GiKbBuffGenRule cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenRule> matchSet = new LinkedList<GiKbBuffGenRule>();
		Iterator<GiKbBuffGenRule> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenRule> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenRule)(schema.getTableGenRule().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			int subClassCode = cur.getClassCode();
			if( IGiKbGenRule.CLASS_CODE == subClassCode ) {
				schema.getTableGenRule().deleteGenRule( Authorization, cur );
			}
			else if( IGiKbGenTrunc.CLASS_CODE == subClassCode ) {
				schema.getTableGenTrunc().deleteGenTrunc( Authorization, (IGiKbGenTrunc)cur );
			}
			else if( IGiKbGenFile.CLASS_CODE == subClassCode ) {
				schema.getTableGenFile().deleteGenFile( Authorization, (IGiKbGenFile)cur );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-delete-by-suffix-class-walker-", (Integer)subClassCode, "Classcode not recognized: " + Integer.toString(subClassCode));
			}
		}
	}

	@Override
	public void deleteGenRuleByAltIdx( IGiKbAuthorization Authorization,
		String argName,
		short argToolSetId,
		Short argScopeDefId,
		short argGenDefId )
	{
		GiKbBuffGenItemByAltIdxKey key = (GiKbBuffGenItemByAltIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByAltIdxKey();
		key.setRequiredName( argName );
		key.setRequiredToolSetId( argToolSetId );
		key.setOptionalScopeDefId( argScopeDefId );
		key.setRequiredGenDefId( argGenDefId );
		deleteGenRuleByAltIdx( Authorization, key );
	}

	@Override
	public void deleteGenRuleByAltIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByAltIdxKey argKey )
	{
		final String S_ProcName = "deleteGenRuleByAltIdx";
		GiKbBuffGenRule cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( argKey.getOptionalScopeDefId() != null ) {
			anyNotNull = true;
		}
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenRule> matchSet = new LinkedList<GiKbBuffGenRule>();
		Iterator<GiKbBuffGenRule> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenRule> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenRule)(schema.getTableGenRule().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			int subClassCode = cur.getClassCode();
			if( IGiKbGenRule.CLASS_CODE == subClassCode ) {
				schema.getTableGenRule().deleteGenRule( Authorization, cur );
			}
			else if( IGiKbGenTrunc.CLASS_CODE == subClassCode ) {
				schema.getTableGenTrunc().deleteGenTrunc( Authorization, (IGiKbGenTrunc)cur );
			}
			else if( IGiKbGenFile.CLASS_CODE == subClassCode ) {
				schema.getTableGenFile().deleteGenFile( Authorization, (IGiKbGenFile)cur );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-delete-by-suffix-class-walker-", (Integer)subClassCode, "Classcode not recognized: " + Integer.toString(subClassCode));
			}
		}
	}

	@Override
	public void deleteGenRuleByGelExecIdx( IGiKbAuthorization Authorization,
		Long argGelExecutableTenantId,
		Long argGelExecutableGelCacheId,
		Long argGelExecutableId )
	{
		GiKbBuffGenItemByGelExecIdxKey key = (GiKbBuffGenItemByGelExecIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByGelExecIdxKey();
		key.setOptionalGelExecutableTenantId( argGelExecutableTenantId );
		key.setOptionalGelExecutableGelCacheId( argGelExecutableGelCacheId );
		key.setOptionalGelExecutableId( argGelExecutableId );
		deleteGenRuleByGelExecIdx( Authorization, key );
	}

	@Override
	public void deleteGenRuleByGelExecIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByGelExecIdxKey argKey )
	{
		final String S_ProcName = "deleteGenRuleByGelExecIdx";
		GiKbBuffGenRule cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalGelExecutableTenantId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalGelExecutableGelCacheId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalGelExecutableId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenRule> matchSet = new LinkedList<GiKbBuffGenRule>();
		Iterator<GiKbBuffGenRule> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenRule> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenRule)(schema.getTableGenRule().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			int subClassCode = cur.getClassCode();
			if( IGiKbGenRule.CLASS_CODE == subClassCode ) {
				schema.getTableGenRule().deleteGenRule( Authorization, cur );
			}
			else if( IGiKbGenTrunc.CLASS_CODE == subClassCode ) {
				schema.getTableGenTrunc().deleteGenTrunc( Authorization, (IGiKbGenTrunc)cur );
			}
			else if( IGiKbGenFile.CLASS_CODE == subClassCode ) {
				schema.getTableGenFile().deleteGenFile( Authorization, (IGiKbGenFile)cur );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-delete-by-suffix-class-walker-", (Integer)subClassCode, "Classcode not recognized: " + Integer.toString(subClassCode));
			}
		}
	}

	@Override
	public void deleteGenRuleByProbeIdx( IGiKbAuthorization Authorization,
		Long argProbeTenantId,
		Long argProbeCartridgeId,
		Long argProbeGenItemId )
	{
		GiKbBuffGenItemByProbeIdxKey key = (GiKbBuffGenItemByProbeIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByProbeIdxKey();
		key.setOptionalProbeTenantId( argProbeTenantId );
		key.setOptionalProbeCartridgeId( argProbeCartridgeId );
		key.setOptionalProbeGenItemId( argProbeGenItemId );
		deleteGenRuleByProbeIdx( Authorization, key );
	}

	@Override
	public void deleteGenRuleByProbeIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByProbeIdxKey argKey )
	{
		final String S_ProcName = "deleteGenRuleByProbeIdx";
		GiKbBuffGenRule cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalProbeTenantId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalProbeCartridgeId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalProbeGenItemId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenRule> matchSet = new LinkedList<GiKbBuffGenRule>();
		Iterator<GiKbBuffGenRule> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenRule> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenRule)(schema.getTableGenRule().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			int subClassCode = cur.getClassCode();
			if( IGiKbGenRule.CLASS_CODE == subClassCode ) {
				schema.getTableGenRule().deleteGenRule( Authorization, cur );
			}
			else if( IGiKbGenTrunc.CLASS_CODE == subClassCode ) {
				schema.getTableGenTrunc().deleteGenTrunc( Authorization, (IGiKbGenTrunc)cur );
			}
			else if( IGiKbGenFile.CLASS_CODE == subClassCode ) {
				schema.getTableGenFile().deleteGenFile( Authorization, (IGiKbGenFile)cur );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-delete-by-suffix-class-walker-", (Integer)subClassCode, "Classcode not recognized: " + Integer.toString(subClassCode));
			}
		}
	}
}
