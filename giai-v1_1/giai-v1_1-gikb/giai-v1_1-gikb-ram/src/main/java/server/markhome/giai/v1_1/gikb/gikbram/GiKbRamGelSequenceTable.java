
// Description: Java 25 in-memory RAM DbIO implementation for GelSequence.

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
 *	GiKbRamGelSequenceTable in-memory RAM DbIO implementation
 *	for GelSequence.
 */
public class GiKbRamGelSequenceTable
	implements IGiKbGelSequenceTable
{
	private IGiKbSchema schema;
	private Map< IGiKbGelInstructionPKey,
				GiKbBuffGelSequence > dictByPKey
		= new HashMap< IGiKbGelInstructionPKey,
				GiKbBuffGelSequence >();
	private Map< GiKbBuffGelSequenceByFirstInstIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelSequence >> dictByFirstInstIdx
		= new HashMap< GiKbBuffGelSequenceByFirstInstIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelSequence >>();
	private Map< GiKbBuffGelSequenceByLastInstIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelSequence >> dictByLastInstIdx
		= new HashMap< GiKbBuffGelSequenceByLastInstIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelSequence >>();

	public GiKbRamGelSequenceTable( IGiKbSchema argSchema ) {
		schema = argSchema;
	}

	public GiKbBuffGelInstruction ensureRec(IGiKbGelInstruction rec) {
		if (rec == null) {
			return( null );
		}
		else {
			return (((GiKbBuffGelInstructionFactoryService)(schema.getGiKbBuffFactory().getFactoryGelInstruction())).ensureRec(rec));
		}
	}

	@Override
	public IGiKbGelSequence createGelSequence( IGiKbAuthorization Authorization,
		IGiKbGelSequence iBuff )
	{
		final String S_ProcName = "createGelSequence";
		
		GiKbBuffGelSequence Buff = (GiKbBuffGelSequence)(schema.getTableGelInstruction().createGelInstruction( Authorization,
			iBuff ));
		GiKbBuffGelInstructionPKey pkey = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		pkey = (GiKbBuffGelInstructionPKey)Buff.getPKey();
		GiKbBuffGelSequenceByFirstInstIdxKey keyFirstInstIdx = (GiKbBuffGelSequenceByFirstInstIdxKey)schema.getGiKbBuffFactory().getFactoryGelSequence().newByFirstInstIdxKey();
		keyFirstInstIdx.setOptionalFirstInstTenantId( Buff.getOptionalFirstInstTenantId() );
		keyFirstInstIdx.setOptionalFirstInstGelCacheId( Buff.getOptionalFirstInstGelCacheId() );
		keyFirstInstIdx.setOptionalFirstInstId( Buff.getOptionalFirstInstId() );

		GiKbBuffGelSequenceByLastInstIdxKey keyLastInstIdx = (GiKbBuffGelSequenceByLastInstIdxKey)schema.getGiKbBuffFactory().getFactoryGelSequence().newByLastInstIdxKey();
		keyLastInstIdx.setOptionalLastInstTenantId( Buff.getOptionalLastInstTenantId() );
		keyLastInstIdx.setOptionalLastInstGelCacheId( Buff.getOptionalLastInstGelCacheId() );
		keyLastInstIdx.setOptionalLastInstId( Buff.getOptionalLastInstId() );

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
				if( null == schema.getTableGelInstruction().readDerivedByPIdx( Authorization,
						Buff.getRequiredTenantId(),
						Buff.getRequiredGelCacheId(),
						Buff.getRequiredGelInstId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Superclass",
						"Superclass",
						"SuperClass",
						"SuperClass",
						"GelInstruction",
						"GelInstruction",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< GiKbBuffGelInstructionPKey, GiKbBuffGelSequence > subdictFirstInstIdx;
		if( dictByFirstInstIdx.containsKey( keyFirstInstIdx ) ) {
			subdictFirstInstIdx = dictByFirstInstIdx.get( keyFirstInstIdx );
		}
		else {
			subdictFirstInstIdx = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelSequence >();
			dictByFirstInstIdx.put( keyFirstInstIdx, subdictFirstInstIdx );
		}
		subdictFirstInstIdx.put( pkey, Buff );

		Map< GiKbBuffGelInstructionPKey, GiKbBuffGelSequence > subdictLastInstIdx;
		if( dictByLastInstIdx.containsKey( keyLastInstIdx ) ) {
			subdictLastInstIdx = dictByLastInstIdx.get( keyLastInstIdx );
		}
		else {
			subdictLastInstIdx = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelSequence >();
			dictByLastInstIdx.put( keyLastInstIdx, subdictLastInstIdx );
		}
		subdictLastInstIdx.put( pkey, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IGiKbGelSequence.CLASS_CODE) {
				GiKbBuffGelSequence retbuff = ((GiKbBuffGelSequence)(schema.getGiKbBuffFactory().getFactoryGelSequence().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else if (classCode == IGiKbGelExecutable.CLASS_CODE) {
				GiKbBuffGelExecutable retbuff = ((GiKbBuffGelExecutable)(schema.getGiKbBuffFactory().getFactoryGelExecutable().newRec()));
				retbuff.set((IGiKbGelExecutable)Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IGiKbGelSequence readDerived( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		{	$implCommaIJavaOptAtomType$ testTenantId = TenantId;
			if (testTenantId == null) {
				return( null );
			}
		}
		{	$implCommaIJavaOptAtomType$ testGelCacheId = GelCacheId;
			if (testGelCacheId == null) {
				return( null );
			}
		}
		{	$implCommaIJavaOptAtomType$ testGelInstId = GelInstId;
			if (testGelInstId == null) {
				return( null );
			}
		}
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		key.setRequiredGelInstId( GelInstId );
		return( readDerived( Authorization, key ) );
	}

	public IGiKbGelSequence readDerived( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "GiKbRamGelSequence.readDerived";
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredGelCacheId( PKey.getRequiredGelCacheId() );
		key.setRequiredGelInstId( PKey.getRequiredGelInstId() );
		IGiKbGelSequence buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelSequence lockDerived( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "GiKbRamGelSequence.lockDerived";
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredGelCacheId( PKey.getRequiredGelCacheId() );
		key.setRequiredGelInstId( PKey.getRequiredGelInstId() );
		IGiKbGelSequence buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelSequence[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "GiKbRamGelSequence.readAllDerived";
		IGiKbGelSequence[] retList = new IGiKbGelSequence[ dictByPKey.values().size() ];
		Iterator< GiKbBuffGelSequence > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IGiKbGelSequence[] readDerivedByTenantIdx( IGiKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readDerivedByTenantIdx";
		IGiKbGelInstruction buffList[] = schema.getTableGelInstruction().readDerivedByTenantIdx( Authorization,
			TenantId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IGiKbGelInstruction buff;
			ArrayList<IGiKbGelSequence> filteredList = new ArrayList<IGiKbGelSequence>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGelSequence ) ) {
					filteredList.add( (IGiKbGelSequence)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGelSequence[0] ) );
		}
	}

	@Override
	public IGiKbGelSequence[] readDerivedByGelCacheIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readDerivedByGelCacheIdx";
		IGiKbGelInstruction buffList[] = schema.getTableGelInstruction().readDerivedByGelCacheIdx( Authorization,
			TenantId,
			GelCacheId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IGiKbGelInstruction buff;
			ArrayList<IGiKbGelSequence> filteredList = new ArrayList<IGiKbGelSequence>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGelSequence ) ) {
					filteredList.add( (IGiKbGelSequence)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGelSequence[0] ) );
		}
	}

	@Override
	public IGiKbGelSequence[] readDerivedByChainIdx( IGiKbAuthorization Authorization,
		Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readDerivedByChainIdx";
		IGiKbGelInstruction buffList[] = schema.getTableGelInstruction().readDerivedByChainIdx( Authorization,
			ChainInstTenantId,
			ChainInstGelCacheId,
			ChainInstGelInstId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IGiKbGelInstruction buff;
			ArrayList<IGiKbGelSequence> filteredList = new ArrayList<IGiKbGelSequence>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGelSequence ) ) {
					filteredList.add( (IGiKbGelSequence)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGelSequence[0] ) );
		}
	}

	@Override
	public IGiKbGelSequence[] readDerivedByFirstInstIdx( IGiKbAuthorization Authorization,
		Long FirstInstTenantId,
		Long FirstInstGelCacheId,
		Long FirstInstId )
	{
		final String S_ProcName = "GiKbRamGelSequence.readDerivedByFirstInstIdx";
		GiKbBuffGelSequenceByFirstInstIdxKey key = (GiKbBuffGelSequenceByFirstInstIdxKey)schema.getGiKbBuffFactory().getFactoryGelSequence().newByFirstInstIdxKey();

		key.setOptionalFirstInstTenantId( FirstInstTenantId );
		key.setOptionalFirstInstGelCacheId( FirstInstGelCacheId );
		key.setOptionalFirstInstId( FirstInstId );
		IGiKbGelSequence[] recArray;
		if( dictByFirstInstIdx.containsKey( key ) ) {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelSequence > subdictFirstInstIdx
				= dictByFirstInstIdx.get( key );
			recArray = new IGiKbGelSequence[ subdictFirstInstIdx.size() ];
			Iterator< GiKbBuffGelSequence > iter = subdictFirstInstIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelSequence > subdictFirstInstIdx
				= new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelSequence >();
			dictByFirstInstIdx.put( key, subdictFirstInstIdx );
			recArray = new IGiKbGelSequence[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGelSequence[] readDerivedByLastInstIdx( IGiKbAuthorization Authorization,
		Long LastInstTenantId,
		Long LastInstGelCacheId,
		Long LastInstId )
	{
		final String S_ProcName = "GiKbRamGelSequence.readDerivedByLastInstIdx";
		GiKbBuffGelSequenceByLastInstIdxKey key = (GiKbBuffGelSequenceByLastInstIdxKey)schema.getGiKbBuffFactory().getFactoryGelSequence().newByLastInstIdxKey();

		key.setOptionalLastInstTenantId( LastInstTenantId );
		key.setOptionalLastInstGelCacheId( LastInstGelCacheId );
		key.setOptionalLastInstId( LastInstId );
		IGiKbGelSequence[] recArray;
		if( dictByLastInstIdx.containsKey( key ) ) {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelSequence > subdictLastInstIdx
				= dictByLastInstIdx.get( key );
			recArray = new IGiKbGelSequence[ subdictLastInstIdx.size() ];
			Iterator< GiKbBuffGelSequence > iter = subdictLastInstIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelSequence > subdictLastInstIdx
				= new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelSequence >();
			dictByLastInstIdx.put( key, subdictLastInstIdx );
			recArray = new IGiKbGelSequence[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGelSequence readDerivedByPIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readDerivedByPIdx() ";
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		key.setRequiredGelInstId( GelInstId );
		IGiKbGelSequence buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelSequence readRec( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		key.setRequiredGelInstId( GelInstId );
		return( readRec( Authorization, key ) );
	}

	@Override
	public IGiKbGelSequence readRec( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "GiKbRamGelSequence.readRec";
		IGiKbGelSequence buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbGelSequence.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelSequence lockRec( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "lockRec";
		IGiKbGelSequence buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbGelSequence.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelSequence[] readAllRec( IGiKbAuthorization Authorization )
	{
		final String S_ProcName = "GiKbRamGelSequence.readAllRec";
		IGiKbGelSequence buff;
		ArrayList<IGiKbGelSequence> filteredList = new ArrayList<IGiKbGelSequence>();
		IGiKbGelSequence[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelSequence.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelSequence[0] ) );
	}

	@Override
	public IGiKbGelSequence readRecByPIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readRecByPIdx() ";
		IGiKbGelSequence buff = readDerivedByPIdx( Authorization,
			TenantId,
			GelCacheId,
			GelInstId );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelInstruction.CLASS_CODE ) ) {
			return( (IGiKbGelSequence)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbGelSequence[] readRecByTenantIdx( IGiKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readRecByTenantIdx() ";
		IGiKbGelSequence buff;
		ArrayList<IGiKbGelSequence> filteredList = new ArrayList<IGiKbGelSequence>();
		IGiKbGelSequence[] buffList = readDerivedByTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelInstruction.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelSequence)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelSequence[0] ) );
	}

	@Override
	public IGiKbGelSequence[] readRecByGelCacheIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readRecByGelCacheIdx() ";
		IGiKbGelSequence buff;
		ArrayList<IGiKbGelSequence> filteredList = new ArrayList<IGiKbGelSequence>();
		IGiKbGelSequence[] buffList = readDerivedByGelCacheIdx( Authorization,
			TenantId,
			GelCacheId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelInstruction.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelSequence)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelSequence[0] ) );
	}

	@Override
	public IGiKbGelSequence[] readRecByChainIdx( IGiKbAuthorization Authorization,
		Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readRecByChainIdx() ";
		IGiKbGelSequence buff;
		ArrayList<IGiKbGelSequence> filteredList = new ArrayList<IGiKbGelSequence>();
		IGiKbGelSequence[] buffList = readDerivedByChainIdx( Authorization,
			ChainInstTenantId,
			ChainInstGelCacheId,
			ChainInstGelInstId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelInstruction.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelSequence)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelSequence[0] ) );
	}

	@Override
	public IGiKbGelSequence[] readRecByFirstInstIdx( IGiKbAuthorization Authorization,
		Long FirstInstTenantId,
		Long FirstInstGelCacheId,
		Long FirstInstId )
	{
		final String S_ProcName = "GiKbRamGelSequence.readRecByFirstInstIdx() ";
		IGiKbGelSequence buff;
		ArrayList<IGiKbGelSequence> filteredList = new ArrayList<IGiKbGelSequence>();
		IGiKbGelSequence[] buffList = readDerivedByFirstInstIdx( Authorization,
			FirstInstTenantId,
			FirstInstGelCacheId,
			FirstInstId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelSequence.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelSequence)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelSequence[0] ) );
	}

	@Override
	public IGiKbGelSequence[] readRecByLastInstIdx( IGiKbAuthorization Authorization,
		Long LastInstTenantId,
		Long LastInstGelCacheId,
		Long LastInstId )
	{
		final String S_ProcName = "GiKbRamGelSequence.readRecByLastInstIdx() ";
		IGiKbGelSequence buff;
		ArrayList<IGiKbGelSequence> filteredList = new ArrayList<IGiKbGelSequence>();
		IGiKbGelSequence[] buffList = readDerivedByLastInstIdx( Authorization,
			LastInstTenantId,
			LastInstGelCacheId,
			LastInstId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelSequence.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelSequence)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelSequence[0] ) );
	}

	@Override
	public IGiKbGelSequence updateGelSequence( IGiKbAuthorization Authorization,
		IGiKbGelSequence iBuff )
	{
		GiKbBuffGelSequence Buff = (GiKbBuffGelSequence)(schema.getTableGelInstruction().updateGelInstruction( Authorization,	iBuff ));
		GiKbBuffGelInstructionPKey pkey = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		pkey = (GiKbBuffGelInstructionPKey)Buff.getPKey();
		GiKbBuffGelSequence existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateGelSequence",
				"Existing record not found",
				"Existing record not found",
				"GelSequence",
				"GelSequence",
				pkey );
		}
		GiKbBuffGelSequenceByFirstInstIdxKey existingKeyFirstInstIdx = (GiKbBuffGelSequenceByFirstInstIdxKey)schema.getGiKbBuffFactory().getFactoryGelSequence().newByFirstInstIdxKey();
		existingKeyFirstInstIdx.setOptionalFirstInstTenantId( existing.getOptionalFirstInstTenantId() );
		existingKeyFirstInstIdx.setOptionalFirstInstGelCacheId( existing.getOptionalFirstInstGelCacheId() );
		existingKeyFirstInstIdx.setOptionalFirstInstId( existing.getOptionalFirstInstId() );

		GiKbBuffGelSequenceByFirstInstIdxKey newKeyFirstInstIdx = (GiKbBuffGelSequenceByFirstInstIdxKey)schema.getGiKbBuffFactory().getFactoryGelSequence().newByFirstInstIdxKey();
		newKeyFirstInstIdx.setOptionalFirstInstTenantId( Buff.getOptionalFirstInstTenantId() );
		newKeyFirstInstIdx.setOptionalFirstInstGelCacheId( Buff.getOptionalFirstInstGelCacheId() );
		newKeyFirstInstIdx.setOptionalFirstInstId( Buff.getOptionalFirstInstId() );

		GiKbBuffGelSequenceByLastInstIdxKey existingKeyLastInstIdx = (GiKbBuffGelSequenceByLastInstIdxKey)schema.getGiKbBuffFactory().getFactoryGelSequence().newByLastInstIdxKey();
		existingKeyLastInstIdx.setOptionalLastInstTenantId( existing.getOptionalLastInstTenantId() );
		existingKeyLastInstIdx.setOptionalLastInstGelCacheId( existing.getOptionalLastInstGelCacheId() );
		existingKeyLastInstIdx.setOptionalLastInstId( existing.getOptionalLastInstId() );

		GiKbBuffGelSequenceByLastInstIdxKey newKeyLastInstIdx = (GiKbBuffGelSequenceByLastInstIdxKey)schema.getGiKbBuffFactory().getFactoryGelSequence().newByLastInstIdxKey();
		newKeyLastInstIdx.setOptionalLastInstTenantId( Buff.getOptionalLastInstTenantId() );
		newKeyLastInstIdx.setOptionalLastInstGelCacheId( Buff.getOptionalLastInstGelCacheId() );
		newKeyLastInstIdx.setOptionalLastInstId( Buff.getOptionalLastInstId() );

		// Check unique indexes

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableGelInstruction().readDerivedByPIdx( Authorization,
						Buff.getRequiredTenantId(),
						Buff.getRequiredGelCacheId(),
						Buff.getRequiredGelInstId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateGelSequence",
						"Superclass",
						"Superclass",
						"SuperClass",
						"SuperClass",
						"GelInstruction",
						"GelInstruction",
						null );
				}
			}
		}

		// Update is valid

		Map< GiKbBuffGelInstructionPKey, GiKbBuffGelSequence > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		subdict = dictByFirstInstIdx.get( existingKeyFirstInstIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByFirstInstIdx.containsKey( newKeyFirstInstIdx ) ) {
			subdict = dictByFirstInstIdx.get( newKeyFirstInstIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelSequence >();
			dictByFirstInstIdx.put( newKeyFirstInstIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByLastInstIdx.get( existingKeyLastInstIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByLastInstIdx.containsKey( newKeyLastInstIdx ) ) {
			subdict = dictByLastInstIdx.get( newKeyLastInstIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelSequence >();
			dictByLastInstIdx.put( newKeyLastInstIdx, subdict );
		}
		subdict.put( pkey, Buff );

		return(Buff);
	}

	@Override
	public void deleteGelSequence( IGiKbAuthorization Authorization,
		IGiKbGelSequence iBuff )
	{
		final String S_ProcName = "GiKbRamGelSequenceTable.deleteGelSequence() ";
		GiKbBuffGelSequence Buff = (GiKbBuffGelSequence)ensureRec(iBuff);
		int classCode;
		GiKbBuffGelInstructionPKey pkey = (GiKbBuffGelInstructionPKey)(Buff.getPKey());
		GiKbBuffGelSequence existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteGelSequence",
				pkey );
		}
		GiKbBuffGelSequence editSubobj = (GiKbBuffGelSequence)(schema.getTableGelSequence().readDerivedByPIdx( Authorization,
			existing.getRequiredTenantId(),
			existing.getRequiredGelCacheId(),
			existing.getRequiredGelInstId() ));
			editSubobj.setOptionalLookupFirstInst((Long)null, (Long)null, (Long)null);
			editSubobj.setOptionalLookupLastInst((Long)null, (Long)null, (Long)null);
		classCode = editSubobj.getClassCode();
		if( classCode == IGiKbGelSequence.CLASS_CODE ) {
			schema.getTableGelSequence().updateGelSequence( Authorization, editSubobj );
		}
		else if( classCode == IGiKbGelExecutable.CLASS_CODE ) {
			schema.getTableGelExecutable().updateGelExecutable( Authorization, (GiKbBuffGelExecutable)editSubobj );
		}
		else {
			throw new CFUnsupportedClassException(getClass(), S_ProcName, "-delete-clear-root-subobject-refs-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
		}
		existing = editSubobj;
					schema.getTableGelCall().deleteGelCallBySeqIdx( Authorization,
						existing.getRequiredTenantId(),
						existing.getRequiredGelCacheId(),
						existing.getRequiredGelInstId() );
		GiKbBuffGelSequenceByFirstInstIdxKey keyFirstInstIdx = (GiKbBuffGelSequenceByFirstInstIdxKey)schema.getGiKbBuffFactory().getFactoryGelSequence().newByFirstInstIdxKey();
		keyFirstInstIdx.setOptionalFirstInstTenantId( existing.getOptionalFirstInstTenantId() );
		keyFirstInstIdx.setOptionalFirstInstGelCacheId( existing.getOptionalFirstInstGelCacheId() );
		keyFirstInstIdx.setOptionalFirstInstId( existing.getOptionalFirstInstId() );

		GiKbBuffGelSequenceByLastInstIdxKey keyLastInstIdx = (GiKbBuffGelSequenceByLastInstIdxKey)schema.getGiKbBuffFactory().getFactoryGelSequence().newByLastInstIdxKey();
		keyLastInstIdx.setOptionalLastInstTenantId( existing.getOptionalLastInstTenantId() );
		keyLastInstIdx.setOptionalLastInstGelCacheId( existing.getOptionalLastInstGelCacheId() );
		keyLastInstIdx.setOptionalLastInstId( existing.getOptionalLastInstId() );

		// Validate reverse foreign keys

		if( schema.getTableGelExecutable().readDerivedByPIdx( Authorization,
					existing.getRequiredTenantId(),
					existing.getRequiredGelCacheId(),
					existing.getRequiredGelInstId() ) != null )
		{
			throw new CFDependentsDetectedException( getClass(),
				"deleteGelSequence",
				"Superclass",
				"Superclass",
				"SuperClass",
				"SuperClass",
				"GelExecutable",
				"GelExecutable",
				pkey );
		}

		// Delete is valid
		Map< GiKbBuffGelInstructionPKey, GiKbBuffGelSequence > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByFirstInstIdx.get( keyFirstInstIdx );
		subdict.remove( pkey );

		subdict = dictByLastInstIdx.get( keyLastInstIdx );
		subdict.remove( pkey );

		schema.getTableGelInstruction().deleteGelInstruction( Authorization,
			Buff );
	}
	@Override
	public void deleteGelSequenceByFirstInstIdx( IGiKbAuthorization Authorization,
		Long argFirstInstTenantId,
		Long argFirstInstGelCacheId,
		Long argFirstInstId )
	{
		GiKbBuffGelSequenceByFirstInstIdxKey key = (GiKbBuffGelSequenceByFirstInstIdxKey)schema.getGiKbBuffFactory().getFactoryGelSequence().newByFirstInstIdxKey();
		key.setOptionalFirstInstTenantId( argFirstInstTenantId );
		key.setOptionalFirstInstGelCacheId( argFirstInstGelCacheId );
		key.setOptionalFirstInstId( argFirstInstId );
		deleteGelSequenceByFirstInstIdx( Authorization, key );
	}

	@Override
	public void deleteGelSequenceByFirstInstIdx( IGiKbAuthorization Authorization,
		IGiKbGelSequenceByFirstInstIdxKey argKey )
	{
		final String S_ProcName = "deleteGelSequenceByFirstInstIdx";
		GiKbBuffGelSequence cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalFirstInstTenantId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalFirstInstGelCacheId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalFirstInstId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelSequence> matchSet = new LinkedList<GiKbBuffGelSequence>();
		Iterator<GiKbBuffGelSequence> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelSequence> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelSequence)(schema.getTableGelSequence().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			int subClassCode = cur.getClassCode();
			if( IGiKbGelSequence.CLASS_CODE == subClassCode ) {
				schema.getTableGelSequence().deleteGelSequence( Authorization, cur );
			}
			else if( IGiKbGelExecutable.CLASS_CODE == subClassCode ) {
				schema.getTableGelExecutable().deleteGelExecutable( Authorization, (IGiKbGelExecutable)cur );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-delete-by-suffix-class-walker-", (Integer)subClassCode, "Classcode not recognized: " + Integer.toString(subClassCode));
			}
		}
	}

	@Override
	public void deleteGelSequenceByLastInstIdx( IGiKbAuthorization Authorization,
		Long argLastInstTenantId,
		Long argLastInstGelCacheId,
		Long argLastInstId )
	{
		GiKbBuffGelSequenceByLastInstIdxKey key = (GiKbBuffGelSequenceByLastInstIdxKey)schema.getGiKbBuffFactory().getFactoryGelSequence().newByLastInstIdxKey();
		key.setOptionalLastInstTenantId( argLastInstTenantId );
		key.setOptionalLastInstGelCacheId( argLastInstGelCacheId );
		key.setOptionalLastInstId( argLastInstId );
		deleteGelSequenceByLastInstIdx( Authorization, key );
	}

	@Override
	public void deleteGelSequenceByLastInstIdx( IGiKbAuthorization Authorization,
		IGiKbGelSequenceByLastInstIdxKey argKey )
	{
		final String S_ProcName = "deleteGelSequenceByLastInstIdx";
		GiKbBuffGelSequence cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalLastInstTenantId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalLastInstGelCacheId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalLastInstId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelSequence> matchSet = new LinkedList<GiKbBuffGelSequence>();
		Iterator<GiKbBuffGelSequence> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelSequence> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelSequence)(schema.getTableGelSequence().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			int subClassCode = cur.getClassCode();
			if( IGiKbGelSequence.CLASS_CODE == subClassCode ) {
				schema.getTableGelSequence().deleteGelSequence( Authorization, cur );
			}
			else if( IGiKbGelExecutable.CLASS_CODE == subClassCode ) {
				schema.getTableGelExecutable().deleteGelExecutable( Authorization, (IGiKbGelExecutable)cur );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-delete-by-suffix-class-walker-", (Integer)subClassCode, "Classcode not recognized: " + Integer.toString(subClassCode));
			}
		}
	}

	@Override
	public void deleteGelSequenceByPIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		key.setRequiredGelInstId( GelInstId );
		deleteGelSequenceByPIdx( Authorization, key );
	}

	@Override
	public void deleteGelSequenceByPIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "deleteGelSequenceByPIdx";
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredGelCacheId( PKey.getRequiredGelCacheId() );
		key.setRequiredGelInstId( PKey.getRequiredGelInstId() );
		GiKbBuffGelInstructionPKey argKey = key;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		GiKbBuffGelSequence cur;
		LinkedList<GiKbBuffGelSequence> matchSet = new LinkedList<GiKbBuffGelSequence>();
		Iterator<GiKbBuffGelSequence> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelSequence> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelSequence)(schema.getTableGelSequence().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			int subClassCode = cur.getClassCode();
			if( IGiKbGelSequence.CLASS_CODE == subClassCode ) {
				schema.getTableGelSequence().deleteGelSequence( Authorization, cur );
			}
			else if( IGiKbGelExecutable.CLASS_CODE == subClassCode ) {
				schema.getTableGelExecutable().deleteGelExecutable( Authorization, (IGiKbGelExecutable)cur );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-delete-by-suffix-class-walker-", (Integer)subClassCode, "Classcode not recognized: " + Integer.toString(subClassCode));
			}
		}
	}

	@Override
	public void deleteGelSequenceByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		GiKbBuffGelInstructionByTenantIdxKey key = (GiKbBuffGelInstructionByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryGelInstruction().newByTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteGelSequenceByTenantIdx( Authorization, key );
	}

	@Override
	public void deleteGelSequenceByTenantIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionByTenantIdxKey argKey )
	{
		final String S_ProcName = "deleteGelSequenceByTenantIdx";
		GiKbBuffGelSequence cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelSequence> matchSet = new LinkedList<GiKbBuffGelSequence>();
		Iterator<GiKbBuffGelSequence> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelSequence> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelSequence)(schema.getTableGelSequence().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			int subClassCode = cur.getClassCode();
			if( IGiKbGelSequence.CLASS_CODE == subClassCode ) {
				schema.getTableGelSequence().deleteGelSequence( Authorization, cur );
			}
			else if( IGiKbGelExecutable.CLASS_CODE == subClassCode ) {
				schema.getTableGelExecutable().deleteGelExecutable( Authorization, (IGiKbGelExecutable)cur );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-delete-by-suffix-class-walker-", (Integer)subClassCode, "Classcode not recognized: " + Integer.toString(subClassCode));
			}
		}
	}

	@Override
	public void deleteGelSequenceByGelCacheIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId )
	{
		GiKbBuffGelInstructionByGelCacheIdxKey key = (GiKbBuffGelInstructionByGelCacheIdxKey)schema.getGiKbBuffFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredGelCacheId( argGelCacheId );
		deleteGelSequenceByGelCacheIdx( Authorization, key );
	}

	@Override
	public void deleteGelSequenceByGelCacheIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionByGelCacheIdxKey argKey )
	{
		final String S_ProcName = "deleteGelSequenceByGelCacheIdx";
		GiKbBuffGelSequence cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelSequence> matchSet = new LinkedList<GiKbBuffGelSequence>();
		Iterator<GiKbBuffGelSequence> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelSequence> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelSequence)(schema.getTableGelSequence().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			int subClassCode = cur.getClassCode();
			if( IGiKbGelSequence.CLASS_CODE == subClassCode ) {
				schema.getTableGelSequence().deleteGelSequence( Authorization, cur );
			}
			else if( IGiKbGelExecutable.CLASS_CODE == subClassCode ) {
				schema.getTableGelExecutable().deleteGelExecutable( Authorization, (IGiKbGelExecutable)cur );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-delete-by-suffix-class-walker-", (Integer)subClassCode, "Classcode not recognized: " + Integer.toString(subClassCode));
			}
		}
	}

	@Override
	public void deleteGelSequenceByChainIdx( IGiKbAuthorization Authorization,
		Long argChainInstTenantId,
		Long argChainInstGelCacheId,
		Long argChainInstGelInstId )
	{
		GiKbBuffGelInstructionByChainIdxKey key = (GiKbBuffGelInstructionByChainIdxKey)schema.getGiKbBuffFactory().getFactoryGelInstruction().newByChainIdxKey();
		key.setOptionalChainInstTenantId( argChainInstTenantId );
		key.setOptionalChainInstGelCacheId( argChainInstGelCacheId );
		key.setOptionalChainInstGelInstId( argChainInstGelInstId );
		deleteGelSequenceByChainIdx( Authorization, key );
	}

	@Override
	public void deleteGelSequenceByChainIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionByChainIdxKey argKey )
	{
		final String S_ProcName = "deleteGelSequenceByChainIdx";
		GiKbBuffGelSequence cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalChainInstTenantId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalChainInstGelCacheId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalChainInstGelInstId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelSequence> matchSet = new LinkedList<GiKbBuffGelSequence>();
		Iterator<GiKbBuffGelSequence> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelSequence> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelSequence)(schema.getTableGelSequence().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			int subClassCode = cur.getClassCode();
			if( IGiKbGelSequence.CLASS_CODE == subClassCode ) {
				schema.getTableGelSequence().deleteGelSequence( Authorization, cur );
			}
			else if( IGiKbGelExecutable.CLASS_CODE == subClassCode ) {
				schema.getTableGelExecutable().deleteGelExecutable( Authorization, (IGiKbGelExecutable)cur );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-delete-by-suffix-class-walker-", (Integer)subClassCode, "Classcode not recognized: " + Integer.toString(subClassCode));
			}
		}
	}
}
