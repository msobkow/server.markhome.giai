
// Description: Java 25 in-memory RAM DbIO implementation for GelError.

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
 *	GiKbRamGelErrorTable in-memory RAM DbIO implementation
 *	for GelError.
 */
public class GiKbRamGelErrorTable
	implements IGiKbGelErrorTable
{
	private IGiKbSchema schema;
	private Map< IGiKbGelInstructionPKey,
				GiKbBuffGelError > dictByPKey
		= new HashMap< IGiKbGelInstructionPKey,
				GiKbBuffGelError >();

	public GiKbRamGelErrorTable( IGiKbSchema argSchema ) {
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
	public IGiKbGelError createGelError( IGiKbAuthorization Authorization,
		IGiKbGelError iBuff )
	{
		final String S_ProcName = "createGelError";
		
		GiKbBuffGelError Buff = (GiKbBuffGelError)(schema.getTableGelBoilerplate().createGelBoilerplate( Authorization,
			iBuff ));
		GiKbBuffGelInstructionPKey pkey = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		pkey = (GiKbBuffGelInstructionPKey)Buff.getPKey();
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
				if( null == schema.getTableGelBoilerplate().readDerivedByPIdx( Authorization,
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
						"GelBoilerplate",
						"GelBoilerplate",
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
			if (classCode == IGiKbGelError.CLASS_CODE) {
				GiKbBuffGelError retbuff = ((GiKbBuffGelError)(schema.getGiKbBuffFactory().getFactoryGelError().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IGiKbGelError readDerived( IGiKbAuthorization Authorization,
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

	public IGiKbGelError readDerived( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "GiKbRamGelError.readDerived";
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredGelCacheId( PKey.getRequiredGelCacheId() );
		key.setRequiredGelInstId( PKey.getRequiredGelInstId() );
		IGiKbGelError buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelError lockDerived( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "GiKbRamGelError.lockDerived";
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredGelCacheId( PKey.getRequiredGelCacheId() );
		key.setRequiredGelInstId( PKey.getRequiredGelInstId() );
		IGiKbGelError buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelError[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "GiKbRamGelError.readAllDerived";
		IGiKbGelError[] retList = new IGiKbGelError[ dictByPKey.values().size() ];
		Iterator< GiKbBuffGelError > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IGiKbGelError[] readDerivedByTenantIdx( IGiKbAuthorization Authorization,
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
			ArrayList<IGiKbGelError> filteredList = new ArrayList<IGiKbGelError>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGelError ) ) {
					filteredList.add( (IGiKbGelError)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGelError[0] ) );
		}
	}

	@Override
	public IGiKbGelError[] readDerivedByGelCacheIdx( IGiKbAuthorization Authorization,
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
			ArrayList<IGiKbGelError> filteredList = new ArrayList<IGiKbGelError>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGelError ) ) {
					filteredList.add( (IGiKbGelError)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGelError[0] ) );
		}
	}

	@Override
	public IGiKbGelError[] readDerivedByChainIdx( IGiKbAuthorization Authorization,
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
			ArrayList<IGiKbGelError> filteredList = new ArrayList<IGiKbGelError>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGelError ) ) {
					filteredList.add( (IGiKbGelError)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGelError[0] ) );
		}
	}

	@Override
	public IGiKbGelError readDerivedByPIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readDerivedByPIdx() ";
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		key.setRequiredGelInstId( GelInstId );
		IGiKbGelError buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelError readRec( IGiKbAuthorization Authorization,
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
	public IGiKbGelError readRec( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "GiKbRamGelError.readRec";
		IGiKbGelError buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbGelError.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelError lockRec( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "lockRec";
		IGiKbGelError buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbGelError.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelError[] readAllRec( IGiKbAuthorization Authorization )
	{
		final String S_ProcName = "GiKbRamGelError.readAllRec";
		IGiKbGelError buff;
		ArrayList<IGiKbGelError> filteredList = new ArrayList<IGiKbGelError>();
		IGiKbGelError[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelError.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelError[0] ) );
	}

	@Override
	public IGiKbGelError readRecByPIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readRecByPIdx() ";
		IGiKbGelError buff = readDerivedByPIdx( Authorization,
			TenantId,
			GelCacheId,
			GelInstId );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelInstruction.CLASS_CODE ) ) {
			return( (IGiKbGelError)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbGelError[] readRecByTenantIdx( IGiKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readRecByTenantIdx() ";
		IGiKbGelError buff;
		ArrayList<IGiKbGelError> filteredList = new ArrayList<IGiKbGelError>();
		IGiKbGelError[] buffList = readDerivedByTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelInstruction.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelError)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelError[0] ) );
	}

	@Override
	public IGiKbGelError[] readRecByGelCacheIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readRecByGelCacheIdx() ";
		IGiKbGelError buff;
		ArrayList<IGiKbGelError> filteredList = new ArrayList<IGiKbGelError>();
		IGiKbGelError[] buffList = readDerivedByGelCacheIdx( Authorization,
			TenantId,
			GelCacheId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelInstruction.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelError)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelError[0] ) );
	}

	@Override
	public IGiKbGelError[] readRecByChainIdx( IGiKbAuthorization Authorization,
		Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readRecByChainIdx() ";
		IGiKbGelError buff;
		ArrayList<IGiKbGelError> filteredList = new ArrayList<IGiKbGelError>();
		IGiKbGelError[] buffList = readDerivedByChainIdx( Authorization,
			ChainInstTenantId,
			ChainInstGelCacheId,
			ChainInstGelInstId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelInstruction.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelError)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelError[0] ) );
	}

	@Override
	public IGiKbGelError updateGelError( IGiKbAuthorization Authorization,
		IGiKbGelError iBuff )
	{
		GiKbBuffGelError Buff = (GiKbBuffGelError)(schema.getTableGelBoilerplate().updateGelBoilerplate( Authorization,	iBuff ));
		GiKbBuffGelInstructionPKey pkey = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		pkey = (GiKbBuffGelInstructionPKey)Buff.getPKey();
		GiKbBuffGelError existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateGelError",
				"Existing record not found",
				"Existing record not found",
				"GelError",
				"GelError",
				pkey );
		}
		// Check unique indexes

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableGelBoilerplate().readDerivedByPIdx( Authorization,
						Buff.getRequiredTenantId(),
						Buff.getRequiredGelCacheId(),
						Buff.getRequiredGelInstId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateGelError",
						"Superclass",
						"Superclass",
						"SuperClass",
						"SuperClass",
						"GelBoilerplate",
						"GelBoilerplate",
						null );
				}
			}
		}

		// Update is valid

		Map< GiKbBuffGelInstructionPKey, GiKbBuffGelError > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		return(Buff);
	}

	@Override
	public void deleteGelError( IGiKbAuthorization Authorization,
		IGiKbGelError iBuff )
	{
		final String S_ProcName = "GiKbRamGelErrorTable.deleteGelError() ";
		GiKbBuffGelError Buff = (GiKbBuffGelError)ensureRec(iBuff);
		int classCode;
		GiKbBuffGelInstructionPKey pkey = (GiKbBuffGelInstructionPKey)(Buff.getPKey());
		GiKbBuffGelError existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteGelError",
				pkey );
		}
		// Validate reverse foreign keys

		// Delete is valid
		Map< GiKbBuffGelInstructionPKey, GiKbBuffGelError > subdict;

		dictByPKey.remove( pkey );

		schema.getTableGelBoilerplate().deleteGelBoilerplate( Authorization,
			Buff );
	}
	@Override
	public void deleteGelErrorByPIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		key.setRequiredGelInstId( GelInstId );
		deleteGelErrorByPIdx( Authorization, key );
	}

	@Override
	public void deleteGelErrorByPIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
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
		GiKbBuffGelError cur;
		LinkedList<GiKbBuffGelError> matchSet = new LinkedList<GiKbBuffGelError>();
		Iterator<GiKbBuffGelError> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelError> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelError)(schema.getTableGelError().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelError( Authorization, cur );
		}
	}

	@Override
	public void deleteGelErrorByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		GiKbBuffGelInstructionByTenantIdxKey key = (GiKbBuffGelInstructionByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryGelInstruction().newByTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteGelErrorByTenantIdx( Authorization, key );
	}

	@Override
	public void deleteGelErrorByTenantIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionByTenantIdxKey argKey )
	{
		GiKbBuffGelError cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelError> matchSet = new LinkedList<GiKbBuffGelError>();
		Iterator<GiKbBuffGelError> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelError> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelError)(schema.getTableGelError().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelError( Authorization, cur );
		}
	}

	@Override
	public void deleteGelErrorByGelCacheIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId )
	{
		GiKbBuffGelInstructionByGelCacheIdxKey key = (GiKbBuffGelInstructionByGelCacheIdxKey)schema.getGiKbBuffFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredGelCacheId( argGelCacheId );
		deleteGelErrorByGelCacheIdx( Authorization, key );
	}

	@Override
	public void deleteGelErrorByGelCacheIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionByGelCacheIdxKey argKey )
	{
		GiKbBuffGelError cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelError> matchSet = new LinkedList<GiKbBuffGelError>();
		Iterator<GiKbBuffGelError> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelError> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelError)(schema.getTableGelError().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelError( Authorization, cur );
		}
	}

	@Override
	public void deleteGelErrorByChainIdx( IGiKbAuthorization Authorization,
		Long argChainInstTenantId,
		Long argChainInstGelCacheId,
		Long argChainInstGelInstId )
	{
		GiKbBuffGelInstructionByChainIdxKey key = (GiKbBuffGelInstructionByChainIdxKey)schema.getGiKbBuffFactory().getFactoryGelInstruction().newByChainIdxKey();
		key.setOptionalChainInstTenantId( argChainInstTenantId );
		key.setOptionalChainInstGelCacheId( argChainInstGelCacheId );
		key.setOptionalChainInstGelInstId( argChainInstGelInstId );
		deleteGelErrorByChainIdx( Authorization, key );
	}

	@Override
	public void deleteGelErrorByChainIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionByChainIdxKey argKey )
	{
		GiKbBuffGelError cur;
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
		LinkedList<GiKbBuffGelError> matchSet = new LinkedList<GiKbBuffGelError>();
		Iterator<GiKbBuffGelError> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelError> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelError)(schema.getTableGelError().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelError( Authorization, cur );
		}
	}
}
