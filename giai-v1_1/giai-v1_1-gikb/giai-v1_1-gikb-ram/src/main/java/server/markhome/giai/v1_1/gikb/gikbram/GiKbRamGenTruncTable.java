
// Description: Java 25 in-memory RAM DbIO implementation for GenTrunc.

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
 *	GiKbRamGenTruncTable in-memory RAM DbIO implementation
 *	for GenTrunc.
 */
public class GiKbRamGenTruncTable
	implements IGiKbGenTruncTable
{
	private IGiKbSchema schema;
	private Map< IGiKbGenItemPKey,
				GiKbBuffGenTrunc > dictByPKey
		= new HashMap< IGiKbGenItemPKey,
				GiKbBuffGenTrunc >();

	public GiKbRamGenTruncTable( IGiKbSchema argSchema ) {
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
	public IGiKbGenTrunc createGenTrunc( IGiKbAuthorization Authorization,
		IGiKbGenTrunc iBuff )
	{
		final String S_ProcName = "createGenTrunc";
		
		GiKbBuffGenTrunc Buff = (GiKbBuffGenTrunc)(schema.getTableGenRule().createGenRule( Authorization,
			iBuff ));
		GiKbBuffGenItemPKey pkey = (GiKbBuffGenItemPKey)(schema.getGiKbBuffFactory().getFactoryGenItem().newPKey());
		pkey = (GiKbBuffGenItemPKey)Buff.getPKey();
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
				if( null == schema.getTableGenRule().readDerivedByItemIdIdx( Authorization,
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
						"GenRule",
						"GenRule",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IGiKbGenTrunc.CLASS_CODE) {
				GiKbBuffGenTrunc retbuff = ((GiKbBuffGenTrunc)(schema.getGiKbBuffFactory().getFactoryGenTrunc().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IGiKbGenTrunc readDerived( IGiKbAuthorization Authorization,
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

	public IGiKbGenTrunc readDerived( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey PKey )
	{
		final String S_ProcName = "GiKbRamGenTrunc.readDerived";
		GiKbBuffGenItemPKey key = (GiKbBuffGenItemPKey)(schema.getGiKbBuffFactory().getFactoryGenItem().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredCartridgeId( PKey.getRequiredCartridgeId() );
		key.setRequiredItemId( PKey.getRequiredItemId() );
		IGiKbGenTrunc buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGenTrunc lockDerived( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey PKey )
	{
		final String S_ProcName = "GiKbRamGenTrunc.lockDerived";
		GiKbBuffGenItemPKey key = (GiKbBuffGenItemPKey)(schema.getGiKbBuffFactory().getFactoryGenItem().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredCartridgeId( PKey.getRequiredCartridgeId() );
		key.setRequiredItemId( PKey.getRequiredItemId() );
		IGiKbGenTrunc buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGenTrunc[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "GiKbRamGenTrunc.readAllDerived";
		IGiKbGenTrunc[] retList = new IGiKbGenTrunc[ dictByPKey.values().size() ];
		Iterator< GiKbBuffGenTrunc > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IGiKbGenTrunc[] readDerivedByTenantIdx( IGiKbAuthorization Authorization,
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
			ArrayList<IGiKbGenTrunc> filteredList = new ArrayList<IGiKbGenTrunc>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGenTrunc ) ) {
					filteredList.add( (IGiKbGenTrunc)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGenTrunc[0] ) );
		}
	}

	@Override
	public IGiKbGenTrunc[] readDerivedByCartIdx( IGiKbAuthorization Authorization,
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
			ArrayList<IGiKbGenTrunc> filteredList = new ArrayList<IGiKbGenTrunc>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGenTrunc ) ) {
					filteredList.add( (IGiKbGenTrunc)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGenTrunc[0] ) );
		}
	}

	@Override
	public IGiKbGenTrunc[] readDerivedByRuleTypeIdx( IGiKbAuthorization Authorization,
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
			ArrayList<IGiKbGenTrunc> filteredList = new ArrayList<IGiKbGenTrunc>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGenTrunc ) ) {
					filteredList.add( (IGiKbGenTrunc)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGenTrunc[0] ) );
		}
	}

	@Override
	public IGiKbGenTrunc[] readDerivedByToolSetIdx( IGiKbAuthorization Authorization,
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
			ArrayList<IGiKbGenTrunc> filteredList = new ArrayList<IGiKbGenTrunc>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGenTrunc ) ) {
					filteredList.add( (IGiKbGenTrunc)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGenTrunc[0] ) );
		}
	}

	@Override
	public IGiKbGenTrunc[] readDerivedByScopeIdx( IGiKbAuthorization Authorization,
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
			ArrayList<IGiKbGenTrunc> filteredList = new ArrayList<IGiKbGenTrunc>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGenTrunc ) ) {
					filteredList.add( (IGiKbGenTrunc)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGenTrunc[0] ) );
		}
	}

	@Override
	public IGiKbGenTrunc[] readDerivedByGenDefIdx( IGiKbAuthorization Authorization,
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
			ArrayList<IGiKbGenTrunc> filteredList = new ArrayList<IGiKbGenTrunc>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGenTrunc ) ) {
					filteredList.add( (IGiKbGenTrunc)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGenTrunc[0] ) );
		}
	}

	@Override
	public IGiKbGenTrunc readDerivedByAltIdx( IGiKbAuthorization Authorization,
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
		else if( buff instanceof IGiKbGenTrunc ) {
			return( (IGiKbGenTrunc)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbGenTrunc[] readDerivedByGelExecIdx( IGiKbAuthorization Authorization,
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
			ArrayList<IGiKbGenTrunc> filteredList = new ArrayList<IGiKbGenTrunc>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGenTrunc ) ) {
					filteredList.add( (IGiKbGenTrunc)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGenTrunc[0] ) );
		}
	}

	@Override
	public IGiKbGenTrunc[] readDerivedByProbeIdx( IGiKbAuthorization Authorization,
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
			ArrayList<IGiKbGenTrunc> filteredList = new ArrayList<IGiKbGenTrunc>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGenTrunc ) ) {
					filteredList.add( (IGiKbGenTrunc)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGenTrunc[0] ) );
		}
	}

	@Override
	public IGiKbGenTrunc[] readDerivedByBodyIdx( IGiKbAuthorization Authorization,
		Long BodyTenantId,
		Long BodyGelCacheId,
		Long BodyGelId )
	{
		final String S_ProcName = "GiKbRamGenRule.readDerivedByBodyIdx";
		IGiKbGenRule buffList[] = schema.getTableGenRule().readDerivedByBodyIdx( Authorization,
			BodyTenantId,
			BodyGelCacheId,
			BodyGelId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IGiKbGenRule buff;
			ArrayList<IGiKbGenTrunc> filteredList = new ArrayList<IGiKbGenTrunc>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGenTrunc ) ) {
					filteredList.add( (IGiKbGenTrunc)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGenTrunc[0] ) );
		}
	}

	@Override
	public IGiKbGenTrunc readDerivedByItemIdIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long CartridgeId,
		long ItemId )
	{
		final String S_ProcName = "GiKbRamGenItem.readDerivedByItemIdIdx() ";
		GiKbBuffGenItemPKey key = (GiKbBuffGenItemPKey)(schema.getGiKbBuffFactory().getFactoryGenItem().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredCartridgeId( CartridgeId );
		key.setRequiredItemId( ItemId );
		IGiKbGenTrunc buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGenTrunc readRec( IGiKbAuthorization Authorization,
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
	public IGiKbGenTrunc readRec( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey PKey )
	{
		final String S_ProcName = "GiKbRamGenTrunc.readRec";
		IGiKbGenTrunc buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbGenTrunc.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGenTrunc lockRec( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey PKey )
	{
		final String S_ProcName = "lockRec";
		IGiKbGenTrunc buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbGenTrunc.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGenTrunc[] readAllRec( IGiKbAuthorization Authorization )
	{
		final String S_ProcName = "GiKbRamGenTrunc.readAllRec";
		IGiKbGenTrunc buff;
		ArrayList<IGiKbGenTrunc> filteredList = new ArrayList<IGiKbGenTrunc>();
		IGiKbGenTrunc[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenTrunc.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenTrunc[0] ) );
	}

	@Override
	public IGiKbGenTrunc readRecByItemIdIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long CartridgeId,
		long ItemId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByItemIdIdx() ";
		IGiKbGenTrunc buff = readDerivedByItemIdIdx( Authorization,
			TenantId,
			CartridgeId,
			ItemId );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
			return( (IGiKbGenTrunc)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbGenTrunc[] readRecByTenantIdx( IGiKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByTenantIdx() ";
		IGiKbGenTrunc buff;
		ArrayList<IGiKbGenTrunc> filteredList = new ArrayList<IGiKbGenTrunc>();
		IGiKbGenTrunc[] buffList = readDerivedByTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenTrunc)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenTrunc[0] ) );
	}

	@Override
	public IGiKbGenTrunc[] readRecByCartIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long CartridgeId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByCartIdx() ";
		IGiKbGenTrunc buff;
		ArrayList<IGiKbGenTrunc> filteredList = new ArrayList<IGiKbGenTrunc>();
		IGiKbGenTrunc[] buffList = readDerivedByCartIdx( Authorization,
			TenantId,
			CartridgeId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenTrunc)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenTrunc[0] ) );
	}

	@Override
	public IGiKbGenTrunc[] readRecByRuleTypeIdx( IGiKbAuthorization Authorization,
		short RuleTypeId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByRuleTypeIdx() ";
		IGiKbGenTrunc buff;
		ArrayList<IGiKbGenTrunc> filteredList = new ArrayList<IGiKbGenTrunc>();
		IGiKbGenTrunc[] buffList = readDerivedByRuleTypeIdx( Authorization,
			RuleTypeId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenTrunc)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenTrunc[0] ) );
	}

	@Override
	public IGiKbGenTrunc[] readRecByToolSetIdx( IGiKbAuthorization Authorization,
		short ToolSetId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByToolSetIdx() ";
		IGiKbGenTrunc buff;
		ArrayList<IGiKbGenTrunc> filteredList = new ArrayList<IGiKbGenTrunc>();
		IGiKbGenTrunc[] buffList = readDerivedByToolSetIdx( Authorization,
			ToolSetId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenTrunc)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenTrunc[0] ) );
	}

	@Override
	public IGiKbGenTrunc[] readRecByScopeIdx( IGiKbAuthorization Authorization,
		Short ScopeDefId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByScopeIdx() ";
		IGiKbGenTrunc buff;
		ArrayList<IGiKbGenTrunc> filteredList = new ArrayList<IGiKbGenTrunc>();
		IGiKbGenTrunc[] buffList = readDerivedByScopeIdx( Authorization,
			ScopeDefId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenTrunc)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenTrunc[0] ) );
	}

	@Override
	public IGiKbGenTrunc[] readRecByGenDefIdx( IGiKbAuthorization Authorization,
		short GenDefId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByGenDefIdx() ";
		IGiKbGenTrunc buff;
		ArrayList<IGiKbGenTrunc> filteredList = new ArrayList<IGiKbGenTrunc>();
		IGiKbGenTrunc[] buffList = readDerivedByGenDefIdx( Authorization,
			GenDefId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenTrunc)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenTrunc[0] ) );
	}

	@Override
	public IGiKbGenTrunc readRecByAltIdx( IGiKbAuthorization Authorization,
		String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByAltIdx() ";
		IGiKbGenTrunc buff = readDerivedByAltIdx( Authorization,
			Name,
			ToolSetId,
			ScopeDefId,
			GenDefId );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
			return( (IGiKbGenTrunc)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbGenTrunc[] readRecByGelExecIdx( IGiKbAuthorization Authorization,
		Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByGelExecIdx() ";
		IGiKbGenTrunc buff;
		ArrayList<IGiKbGenTrunc> filteredList = new ArrayList<IGiKbGenTrunc>();
		IGiKbGenTrunc[] buffList = readDerivedByGelExecIdx( Authorization,
			GelExecutableTenantId,
			GelExecutableGelCacheId,
			GelExecutableId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenTrunc)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenTrunc[0] ) );
	}

	@Override
	public IGiKbGenTrunc[] readRecByProbeIdx( IGiKbAuthorization Authorization,
		Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByProbeIdx() ";
		IGiKbGenTrunc buff;
		ArrayList<IGiKbGenTrunc> filteredList = new ArrayList<IGiKbGenTrunc>();
		IGiKbGenTrunc[] buffList = readDerivedByProbeIdx( Authorization,
			ProbeTenantId,
			ProbeCartridgeId,
			ProbeGenItemId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenTrunc)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenTrunc[0] ) );
	}

	@Override
	public IGiKbGenTrunc[] readRecByBodyIdx( IGiKbAuthorization Authorization,
		Long BodyTenantId,
		Long BodyGelCacheId,
		Long BodyGelId )
	{
		final String S_ProcName = "GiKbRamGenRule.readRecByBodyIdx() ";
		IGiKbGenTrunc buff;
		ArrayList<IGiKbGenTrunc> filteredList = new ArrayList<IGiKbGenTrunc>();
		IGiKbGenTrunc[] buffList = readDerivedByBodyIdx( Authorization,
			BodyTenantId,
			BodyGelCacheId,
			BodyGelId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenRule.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenTrunc)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenTrunc[0] ) );
	}

	@Override
	public IGiKbGenTrunc updateGenTrunc( IGiKbAuthorization Authorization,
		IGiKbGenTrunc iBuff )
	{
		GiKbBuffGenTrunc Buff = (GiKbBuffGenTrunc)(schema.getTableGenRule().updateGenRule( Authorization,	iBuff ));
		GiKbBuffGenItemPKey pkey = (GiKbBuffGenItemPKey)(schema.getGiKbBuffFactory().getFactoryGenItem().newPKey());
		pkey = (GiKbBuffGenItemPKey)Buff.getPKey();
		GiKbBuffGenTrunc existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateGenTrunc",
				"Existing record not found",
				"Existing record not found",
				"GenTrunc",
				"GenTrunc",
				pkey );
		}
		// Check unique indexes

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableGenRule().readDerivedByItemIdIdx( Authorization,
						Buff.getRequiredTenantId(),
						Buff.getRequiredCartridgeId(),
						Buff.getRequiredItemId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateGenTrunc",
						"Superclass",
						"Superclass",
						"SuperClass",
						"SuperClass",
						"GenRule",
						"GenRule",
						null );
				}
			}
		}

		// Update is valid

		Map< GiKbBuffGenItemPKey, GiKbBuffGenTrunc > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		return(Buff);
	}

	@Override
	public void deleteGenTrunc( IGiKbAuthorization Authorization,
		IGiKbGenTrunc iBuff )
	{
		final String S_ProcName = "GiKbRamGenTruncTable.deleteGenTrunc() ";
		GiKbBuffGenTrunc Buff = (GiKbBuffGenTrunc)ensureRec(iBuff);
		int classCode;
		GiKbBuffGenItemPKey pkey = (GiKbBuffGenItemPKey)(Buff.getPKey());
		GiKbBuffGenTrunc existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteGenTrunc",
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
		// Validate reverse foreign keys

		// Delete is valid
		Map< GiKbBuffGenItemPKey, GiKbBuffGenTrunc > subdict;

		dictByPKey.remove( pkey );

		schema.getTableGenRule().deleteGenRule( Authorization,
			Buff );
	}
	@Override
	public void deleteGenTruncByBodyIdx( IGiKbAuthorization Authorization,
		Long argBodyTenantId,
		Long argBodyGelCacheId,
		Long argBodyGelId )
	{
		GiKbBuffGenRuleByBodyIdxKey key = (GiKbBuffGenRuleByBodyIdxKey)schema.getGiKbBuffFactory().getFactoryGenRule().newByBodyIdxKey();
		key.setOptionalBodyTenantId( argBodyTenantId );
		key.setOptionalBodyGelCacheId( argBodyGelCacheId );
		key.setOptionalBodyGelId( argBodyGelId );
		deleteGenTruncByBodyIdx( Authorization, key );
	}

	@Override
	public void deleteGenTruncByBodyIdx( IGiKbAuthorization Authorization,
		IGiKbGenRuleByBodyIdxKey argKey )
	{
		GiKbBuffGenTrunc cur;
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
		LinkedList<GiKbBuffGenTrunc> matchSet = new LinkedList<GiKbBuffGenTrunc>();
		Iterator<GiKbBuffGenTrunc> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenTrunc> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenTrunc)(schema.getTableGenTrunc().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			deleteGenTrunc( Authorization, cur );
		}
	}

	@Override
	public void deleteGenTruncByItemIdIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long CartridgeId,
		long ItemId )
	{
		GiKbBuffGenItemPKey key = (GiKbBuffGenItemPKey)(schema.getGiKbBuffFactory().getFactoryGenItem().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredCartridgeId( CartridgeId );
		key.setRequiredItemId( ItemId );
		deleteGenTruncByItemIdIdx( Authorization, key );
	}

	@Override
	public void deleteGenTruncByItemIdIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey PKey )
	{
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
		GiKbBuffGenTrunc cur;
		LinkedList<GiKbBuffGenTrunc> matchSet = new LinkedList<GiKbBuffGenTrunc>();
		Iterator<GiKbBuffGenTrunc> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenTrunc> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenTrunc)(schema.getTableGenTrunc().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			deleteGenTrunc( Authorization, cur );
		}
	}

	@Override
	public void deleteGenTruncByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		GiKbBuffGenItemByTenantIdxKey key = (GiKbBuffGenItemByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteGenTruncByTenantIdx( Authorization, key );
	}

	@Override
	public void deleteGenTruncByTenantIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByTenantIdxKey argKey )
	{
		GiKbBuffGenTrunc cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenTrunc> matchSet = new LinkedList<GiKbBuffGenTrunc>();
		Iterator<GiKbBuffGenTrunc> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenTrunc> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenTrunc)(schema.getTableGenTrunc().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			deleteGenTrunc( Authorization, cur );
		}
	}

	@Override
	public void deleteGenTruncByCartIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argCartridgeId )
	{
		GiKbBuffGenItemByCartIdxKey key = (GiKbBuffGenItemByCartIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByCartIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredCartridgeId( argCartridgeId );
		deleteGenTruncByCartIdx( Authorization, key );
	}

	@Override
	public void deleteGenTruncByCartIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByCartIdxKey argKey )
	{
		GiKbBuffGenTrunc cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenTrunc> matchSet = new LinkedList<GiKbBuffGenTrunc>();
		Iterator<GiKbBuffGenTrunc> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenTrunc> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenTrunc)(schema.getTableGenTrunc().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			deleteGenTrunc( Authorization, cur );
		}
	}

	@Override
	public void deleteGenTruncByRuleTypeIdx( IGiKbAuthorization Authorization,
		short argRuleTypeId )
	{
		GiKbBuffGenItemByRuleTypeIdxKey key = (GiKbBuffGenItemByRuleTypeIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByRuleTypeIdxKey();
		key.setRequiredRuleTypeId( argRuleTypeId );
		deleteGenTruncByRuleTypeIdx( Authorization, key );
	}

	@Override
	public void deleteGenTruncByRuleTypeIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByRuleTypeIdxKey argKey )
	{
		GiKbBuffGenTrunc cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenTrunc> matchSet = new LinkedList<GiKbBuffGenTrunc>();
		Iterator<GiKbBuffGenTrunc> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenTrunc> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenTrunc)(schema.getTableGenTrunc().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			deleteGenTrunc( Authorization, cur );
		}
	}

	@Override
	public void deleteGenTruncByToolSetIdx( IGiKbAuthorization Authorization,
		short argToolSetId )
	{
		GiKbBuffGenItemByToolSetIdxKey key = (GiKbBuffGenItemByToolSetIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByToolSetIdxKey();
		key.setRequiredToolSetId( argToolSetId );
		deleteGenTruncByToolSetIdx( Authorization, key );
	}

	@Override
	public void deleteGenTruncByToolSetIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByToolSetIdxKey argKey )
	{
		GiKbBuffGenTrunc cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenTrunc> matchSet = new LinkedList<GiKbBuffGenTrunc>();
		Iterator<GiKbBuffGenTrunc> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenTrunc> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenTrunc)(schema.getTableGenTrunc().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			deleteGenTrunc( Authorization, cur );
		}
	}

	@Override
	public void deleteGenTruncByScopeIdx( IGiKbAuthorization Authorization,
		Short argScopeDefId )
	{
		GiKbBuffGenItemByScopeIdxKey key = (GiKbBuffGenItemByScopeIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByScopeIdxKey();
		key.setOptionalScopeDefId( argScopeDefId );
		deleteGenTruncByScopeIdx( Authorization, key );
	}

	@Override
	public void deleteGenTruncByScopeIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByScopeIdxKey argKey )
	{
		GiKbBuffGenTrunc cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalScopeDefId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenTrunc> matchSet = new LinkedList<GiKbBuffGenTrunc>();
		Iterator<GiKbBuffGenTrunc> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenTrunc> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenTrunc)(schema.getTableGenTrunc().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			deleteGenTrunc( Authorization, cur );
		}
	}

	@Override
	public void deleteGenTruncByGenDefIdx( IGiKbAuthorization Authorization,
		short argGenDefId )
	{
		GiKbBuffGenItemByGenDefIdxKey key = (GiKbBuffGenItemByGenDefIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByGenDefIdxKey();
		key.setRequiredGenDefId( argGenDefId );
		deleteGenTruncByGenDefIdx( Authorization, key );
	}

	@Override
	public void deleteGenTruncByGenDefIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByGenDefIdxKey argKey )
	{
		GiKbBuffGenTrunc cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenTrunc> matchSet = new LinkedList<GiKbBuffGenTrunc>();
		Iterator<GiKbBuffGenTrunc> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenTrunc> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenTrunc)(schema.getTableGenTrunc().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			deleteGenTrunc( Authorization, cur );
		}
	}

	@Override
	public void deleteGenTruncByAltIdx( IGiKbAuthorization Authorization,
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
		deleteGenTruncByAltIdx( Authorization, key );
	}

	@Override
	public void deleteGenTruncByAltIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByAltIdxKey argKey )
	{
		GiKbBuffGenTrunc cur;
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
		LinkedList<GiKbBuffGenTrunc> matchSet = new LinkedList<GiKbBuffGenTrunc>();
		Iterator<GiKbBuffGenTrunc> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenTrunc> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenTrunc)(schema.getTableGenTrunc().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			deleteGenTrunc( Authorization, cur );
		}
	}

	@Override
	public void deleteGenTruncByGelExecIdx( IGiKbAuthorization Authorization,
		Long argGelExecutableTenantId,
		Long argGelExecutableGelCacheId,
		Long argGelExecutableId )
	{
		GiKbBuffGenItemByGelExecIdxKey key = (GiKbBuffGenItemByGelExecIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByGelExecIdxKey();
		key.setOptionalGelExecutableTenantId( argGelExecutableTenantId );
		key.setOptionalGelExecutableGelCacheId( argGelExecutableGelCacheId );
		key.setOptionalGelExecutableId( argGelExecutableId );
		deleteGenTruncByGelExecIdx( Authorization, key );
	}

	@Override
	public void deleteGenTruncByGelExecIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByGelExecIdxKey argKey )
	{
		GiKbBuffGenTrunc cur;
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
		LinkedList<GiKbBuffGenTrunc> matchSet = new LinkedList<GiKbBuffGenTrunc>();
		Iterator<GiKbBuffGenTrunc> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenTrunc> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenTrunc)(schema.getTableGenTrunc().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			deleteGenTrunc( Authorization, cur );
		}
	}

	@Override
	public void deleteGenTruncByProbeIdx( IGiKbAuthorization Authorization,
		Long argProbeTenantId,
		Long argProbeCartridgeId,
		Long argProbeGenItemId )
	{
		GiKbBuffGenItemByProbeIdxKey key = (GiKbBuffGenItemByProbeIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByProbeIdxKey();
		key.setOptionalProbeTenantId( argProbeTenantId );
		key.setOptionalProbeCartridgeId( argProbeCartridgeId );
		key.setOptionalProbeGenItemId( argProbeGenItemId );
		deleteGenTruncByProbeIdx( Authorization, key );
	}

	@Override
	public void deleteGenTruncByProbeIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByProbeIdxKey argKey )
	{
		GiKbBuffGenTrunc cur;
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
		LinkedList<GiKbBuffGenTrunc> matchSet = new LinkedList<GiKbBuffGenTrunc>();
		Iterator<GiKbBuffGenTrunc> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenTrunc> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenTrunc)(schema.getTableGenTrunc().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			deleteGenTrunc( Authorization, cur );
		}
	}
}
